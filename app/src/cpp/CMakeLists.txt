cmake_minimum_required(VERSION 3.30.5)

project("secrets")


message("BUILD_TYPE=${BUILD_TYPE}")

if (BUILD_TYPE STREQUAL "encryptedJni")
    add_library(
            ${CMAKE_PROJECT_NAME}
            SHARED
            encrypted_secrets.cpp
    )
elseif (BUILD_TYPE STREQUAL "plainJni")
    add_library(
            ${CMAKE_PROJECT_NAME}
            SHARED
            plain_secrets.cpp
    )
endif()
