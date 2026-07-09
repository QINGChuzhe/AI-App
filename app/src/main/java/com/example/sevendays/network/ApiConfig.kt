package com.example.sevendays.network

object ApiConfig {
    // 默认接口地址（示例），修改为真实地址
    var BASE_URL: String = "http://localhost:8080/"

    fun setBaseUrl(url: String) {
        BASE_URL = url
    }

    // 返回 exams.txt 的完整 URL（注意末尾拼接）
    fun examsUrl(): String {
        return BASE_URL.trimEnd('/') + "/WZJ/exams.txt"
    }

    fun resourceUrl(fileName: String): String {
        if (fileName.startsWith("http://") || fileName.startsWith("https://")) return fileName
        return BASE_URL.trimEnd('/') + "/WZJ/" + fileName
    }
}
