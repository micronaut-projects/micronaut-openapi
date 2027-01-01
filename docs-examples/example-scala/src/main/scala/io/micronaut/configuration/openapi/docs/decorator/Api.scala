package io.micronaut.configuration.openapi.docs.decorator

import io.micronaut.http.annotation.{Body, Get, Post}

trait Api[Req, Resp]:

  @Get("/{id}")
  def get(id: String): Resp

  @Post
  def save(@Body request: Req): Resp
