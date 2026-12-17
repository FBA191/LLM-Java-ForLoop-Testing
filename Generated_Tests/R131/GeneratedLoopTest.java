```java
package com.google.javascript.jscomp;

import java.nio.charset.CharsetEncoder;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public class GeneratedLoopTest extends com.google.javascript.jscomp.CodeGenerator {

    @Test
    public void testStrEscape() {
        // Normal inputs
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\"\"", strEscape("\0\n\r\t\\\"", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0000", "\\u0022", "\\u005c", null));
        Assert.assertEquals("\"\\0\\n\\r\\t\\\\\\u0000\\u0022\\u005c\\u003c\\u003e\\u003c\\u002f\\u0073\\u0063\\u0072\\u003e\"", strEscape("<script>", '\\', "\\u0
