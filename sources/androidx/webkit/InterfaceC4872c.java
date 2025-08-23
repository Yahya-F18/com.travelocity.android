package androidx.webkit;

import androidx.annotation.NonNull;
import java.util.List;
import p282h8.C31506i;
import p282h8.C31509l;

/* compiled from: ProfileStore.java */
/* renamed from: androidx.webkit.c */
/* loaded from: classes12.dex */
public interface InterfaceC4872c {
    @NonNull
    /* renamed from: a */
    static InterfaceC4872c m23256a() {
        if (C31509l.f118128c0.mo93692c()) {
            return C31506i.m93698a();
        }
        throw C31509l.m93701a();
    }

    boolean deleteProfile(@NonNull String str);

    @NonNull
    List<String> getAllProfileNames();

    @NonNull
    InterfaceC4871b getOrCreateProfile(@NonNull String str);

    InterfaceC4871b getProfile(@NonNull String str);
}
