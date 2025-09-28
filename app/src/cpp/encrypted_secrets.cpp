#include <jni.h>
#include <string>

static const std::string XOR_KEY = "MySecretAPIKey123";

std::string xorCipher(const std::string& input, const std::string& key) {
    std::string decoded;
    const size_t key_len = key.length();
    decoded.reserve(input.length() / 2);

    for (size_t i = 0; i < input.length(); i += 2) {
        unsigned int byte_val = std::stoul(input.substr(i, 2), nullptr, 16);
        char keyChar = key[(i / 2) % key_len];
        decoded.push_back(static_cast<char>(byte_val ^ static_cast<unsigned char>(keyChar)));
    }

    return decoded;
}

jstring getApiKey(JNIEnv *env, jobject) {
    const std::string decodedSecret = xorCipher("341626174e13151d6c3b2c32", XOR_KEY);
    return env->NewStringUTF(decodedSecret.c_str());
}

jstring getWeatherEndpoint(JNIEnv *env, jobject) {
    const std::string decodedSecret = xorCipher("621d3211025d575a747f3e2e040d595741", XOR_KEY);
    return env->NewStringUTF(decodedSecret.c_str());
}

jstring getBaseUrl(JNIEnv *env, jobject) {
    const std::string decodedSecret = xorCipher("250d271510484a5b202020650a09545c442818270d06000815317e263902", XOR_KEY);
    return env->NewStringUTF(decodedSecret.c_str());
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
