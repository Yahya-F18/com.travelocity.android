package com.salesforce.marketingcloud.registration;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public interface RegistrationManager {

    /* renamed from: a */
    @NonNull
    public static final String f69333a = C20144g.m57918a("RegistrationManager");

    /* renamed from: b */
    @NonNull
    public static final String f69334b = "Android";

    /* renamed from: c */
    public static final int f69335c = 128;

    @MCKeep
    public interface Editor {
        @NonNull
        Editor addTag(@NonNull String str);

        @NonNull
        Editor addTags(@NonNull Iterable<String> iterable);

        @NonNull
        Editor addTags(@NonNull String... strArr);

        @NonNull
        Editor clearAttribute(@NonNull String str);

        @NonNull
        Editor clearAttributes(@NonNull Iterable<String> iterable);

        @NonNull
        Editor clearAttributes(@NonNull String... strArr);

        @NonNull
        Editor clearTags();

        boolean commit();

        @NonNull
        Editor removeTag(@NonNull String str);

        @NonNull
        Editor removeTags(@NonNull Iterable<String> iterable);

        @NonNull
        Editor removeTags(@NonNull String... strArr);

        @NonNull
        Editor setAttribute(@NonNull String str, @NonNull String str2);

        @NonNull
        Editor setContactKey(@NonNull String str);

        @NonNull
        Editor setSignedString(String str);
    }

    @MCKeep
    public interface RegistrationEventListener {
        void onRegistrationReceived(@NonNull Registration registration);
    }

    @NonNull
    @MCKeep
    Editor edit();

    @NonNull
    @MCKeep
    Map<String, String> getAttributes();

    @MCKeep
    String getContactKey();

    @NonNull
    @MCKeep
    String getDeviceId();

    @MCKeep
    String getSignedString();

    @MCKeep
    String getSystemToken();

    @NonNull
    @MCKeep
    Set<String> getTags();

    @MCKeep
    void registerForRegistrationEvents(@NonNull RegistrationEventListener registrationEventListener);

    @MCKeep
    void unregisterForRegistrationEvents(@NonNull RegistrationEventListener registrationEventListener);
}
