// Write C++ code here.
//


#include <jni.h>
#include <cmath>

// JNI function to implement the isInContact method
extern "C" JNIEXPORT jboolean JNICALL
Java_com_example_burgerbash_GameObject_isInContact(JNIEnv* env, jobject obj, jobject other) {
    // Get the class and field IDs for the current object
    jclass gameObjectClass = env->GetObjectClass(obj);
    jfieldID xFieldID = env->GetFieldID(gameObjectClass, "x", "I");
    jfieldID yFieldID = env->GetFieldID(gameObjectClass, "y", "I");
    jfieldID radiusFieldID = env->GetFieldID(gameObjectClass, "radius", "F");

    // Get the x, y, and radius values of the current object
    int x = env->GetIntField(obj, xFieldID);
    int y = env->GetIntField(obj, yFieldID);
    float radius = env->GetFloatField(obj, radiusFieldID);

    // Get the class and field IDs for the other object
    jclass otherClass = env->GetObjectClass(other);
    jfieldID otherXFieldID = env->GetFieldID(otherClass, "x", "I");
    jfieldID otherYFieldID = env->GetFieldID(otherClass, "y", "I");
    jfieldID otherRadiusFieldID = env->GetFieldID(otherClass, "radius", "F");

    // Get the x, y, and radius values of the other object
    int otherX = env->GetIntField(other, otherXFieldID);
    int otherY = env->GetIntField(other, otherYFieldID);
    float otherRadius = env->GetFloatField(other, otherRadiusFieldID);

    // Calculate the distance between the two objects
    float distanceSquared = std::pow(x - otherX, 2) + std::pow(y - otherY, 2);
    float radiusSumSquared = std::pow(radius + otherRadius, 2);

    // Return true if the objects are in contact, false otherwise
    return distanceSquared < radiusSumSquared;
}