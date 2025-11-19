# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in C:\Users\Admin\AppData\Local\Android\Sdk\tools\proguard\proguard-android.txt
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Add any project specific keep options here:

# If you use reflection, typically to serialize or deserialize JSON objects,
# you need to tell ProGuard not to remove the fields you need.
# For example, if you have a class like this:
#
# public class Foo {
#   public String bar;
# }
#
# and you use GSON to generate a JSON representation of a Foo object,
# ProGuard might remove the `bar` field. To prevent this, add the
# following lines to this file:
#
# -keepclassmembers class com.example.Foo {
#   public <fields>;
# }
