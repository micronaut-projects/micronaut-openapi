package io.micronaut.configuration.openapi.docs.config

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import java.util.List as JList

class TagsGenerationTest:

  @Test
  def tagsAreGeneratedFromTheClassName(): Unit =
    val openApi = OpenApiSpec.load("hello-world-v1.1.yml")

    val tag = openApi.getTags.get(0)
    assertEquals("user-operations", tag.getName)
    assertEquals("User main operations.", tag.getDescription)
    val paths = openApi.getPaths
    assertEquals(JList.of("user-operations"), paths.get("/read/{id}").getGet.getTags)
    assertEquals("read", paths.get("/read/{id}").getGet.getOperationId)
    assertEquals(JList.of("user-operations"), paths.get("/save/{id}").getPost.getTags)
    assertEquals("save2", paths.get("/save/{id}").getPost.getOperationId)
    assertEquals(JList.of("user-operations"), paths.get("/save").getPost.getTags)
    assertEquals("save", paths.get("/save").getPost.getOperationId)
