package com.example.zebracoffeeboss.utils


import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

sealed interface ApiResponse<out R> {
    data class Success<out T>(val data: T) : ApiResponse<T>
    data class Failure(val exception: Exception) : ApiResponse<Nothing>
}

suspend inline fun <reified T> safeAPIRequestCall(
    dispatcher: CoroutineDispatcher = Dispatchers.IO,
    crossinline call: suspend () -> Response<T>,
): ApiResponse<T> {
    return withContext(dispatcher) {
        try {
            val response = call.invoke()
            when (response.code()) {
                in 200..299 -> {
                    response.body()?.let {
                        ApiResponse.Success(it)
                    } ?: ApiResponse.Failure(
                        EmptyBodyException("Response body is null for code ${response.code()}")
                    )
                }
                400 -> {
                    ApiResponse.Failure(UserInputException())
                }
                401 -> {
                    ApiResponse.Failure(UnauthorizedException())
                }

                in 500..511 -> {
                    ApiResponse.Failure(ServerException()) //(ServerException())
                }

                else -> ApiResponse.Failure(Exception()) //(UnknownException(response.body()))
            }
        } catch (e: Exception) {
            ApiResponse.Failure(e)
        }
    }

}

class UserInputException: Exception()
class UnauthorizedException: Exception()
class EmptyBodyException(message: String) : Exception(message)
class ServerException(): Exception()

fun Throwable.isInternetException(): Boolean {
    val value = generateSequence(this) { it.cause }
        .any { it is ConnectException || it is SocketTimeoutException || it is UnknownHostException }
    return value
}


//fun getFailureResponseDetail(jsonString: String?): String{
//    if(jsonString == null) return EMPTY_STRING
//    val errorResponse = Json.decodeFromString<UserInputErrorResponse>(jsonString)
//    return errorResponse.detail
//}

inline fun <T> ApiResponse<T>.handleResponse(
    onSuccess: (T) -> Unit = {},
    onFailure: (Exception) -> Unit = {},
) {
    when (this) {
        is ApiResponse.Success -> onSuccess(data)
        is ApiResponse.Failure -> onFailure(exception)
    }
}
