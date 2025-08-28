package com.example.bookshelf.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


data class Formats(
    val image: String
)
//@Serializable
//data class Formats(
//    @SerialName("application/epub+zip")
//    val applicationEpubZip: String? = null,
//    @SerialName("application/octet-stream")
//    val applicationOctetStream: String? = null,
//    @SerialName("application/rdf+xml")
//    val applicationRdfXml: String? = null,
//    @SerialName("application/x-mobipocket-ebook")
//    val applicationXMobipocketEbook: String? = null,
//    @SerialName("image/jpeg")
//    val imageJpeg: String? = null,
//    @SerialName("text/html")
//    val textHtml: String? = null,
//    @SerialName("text/html; charset=utf-8")
//    val textHtmlUtf8: String? = null,
//    @SerialName("text/plain")
//    val textPlain: String? = null,
//    @SerialName("text/plain; charset=us-ascii")
//    val textPlainUsAscii: String? = null,
//    @SerialName("text/plain; charset=utf-8")
//    val textPlainUtf8: String? = null
//)

//data class Formats(
//    val application/epub+zip: String,
//    val application/octet-stream: String,
//    val application/rdf+xml: String,
//    val application/x-mobipocket-ebook: String,
//    val image/jpeg: String,
//    val text/html: String,
//    val text/html; charset=utf-8: String,
//    val text/plain: String,
//    val text/plain; charset=us-ascii: String,
//    val text/plain; charset=utf-8: String
//)