#include <jni.h>

jstring getApiKey(JNIEnv *env, jobject) {
    return env->NewStringUTF("your-api-key");
}

jstring getWeatherEndpoint(JNIEnv *env, jobject) {
    return env->NewStringUTF("/data/2.5/weather");
}

jstring getBaseUrl(JNIEnv *env, jobject) {
    return env->NewStringUTF("https://api.openweathermap.org");
}

extern "C"
JNIEXPORT jint

JNICALL
JNI_OnLoad(JavaVM *vm, void *) {
    JNIEnv *env = nullptr;
    if (vm->GetEnv(reinterpret_cast<void **>(&env), JNI_VERSION_1_6) != JNI_OK) {
        return JNI_ERR;
    }

    jclass clazz = env->FindClass("com/ryccoatika/secureapikey/data/AppSecrets");
    if (clazz == nullptr) {
        return JNI_ERR;
    }

    JNINativeMethod methods[] = {
            {"getApiKey",          "()Ljava/lang/String;", reinterpret_cast<void *>(getApiKey)},
            {"getWeatherEndpoint", "()Ljava/lang/String;", reinterpret_cast<void *>(getWeatherEndpoint)},
            {"getBaseUrl",         "()Ljava/lang/String;", reinterpret_cast<void *>(getBaseUrl)},
    };

    if (env->RegisterNatives(clazz, methods, sizeof(methods) / sizeof(methods[0])) < 0) {
        return JNI_ERR;
    }

    return JNI_VERSION_1_6;
}
