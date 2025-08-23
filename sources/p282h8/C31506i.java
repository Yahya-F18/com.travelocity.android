package p282h8;

import androidx.annotation.NonNull;
import androidx.webkit.InterfaceC4871b;
import androidx.webkit.InterfaceC4872c;
import ex3.C25966a;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* compiled from: ProfileStoreImpl.java */
/* renamed from: h8.i */
/* loaded from: classes12.dex */
public class C31506i implements InterfaceC4872c {

    /* renamed from: b */
    public static InterfaceC4872c f118091b;

    /* renamed from: a */
    public final ProfileStoreBoundaryInterface f118092a;

    public C31506i(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.f118092a = profileStoreBoundaryInterface;
    }

    @NonNull
    /* renamed from: a */
    public static InterfaceC4872c m93698a() {
        if (f118091b == null) {
            f118091b = new C31506i(C31510m.m93707d().getProfileStore());
        }
        return f118091b;
    }

    @Override // androidx.webkit.InterfaceC4872c
    public boolean deleteProfile(@NonNull String str) throws IllegalStateException {
        if (C31509l.f118128c0.mo93692c()) {
            return this.f118092a.deleteProfile(str);
        }
        throw C31509l.m93701a();
    }

    @Override // androidx.webkit.InterfaceC4872c
    @NonNull
    public List<String> getAllProfileNames() {
        if (C31509l.f118128c0.mo93692c()) {
            return this.f118092a.getAllProfileNames();
        }
        throw C31509l.m93701a();
    }

    @Override // androidx.webkit.InterfaceC4872c
    @NonNull
    public InterfaceC4871b getOrCreateProfile(@NonNull String str) {
        if (C31509l.f118128c0.mo93692c()) {
            return new C31505h((ProfileBoundaryInterface) C25966a.m76927a(ProfileBoundaryInterface.class, this.f118092a.getOrCreateProfile(str)));
        }
        throw C31509l.m93701a();
    }

    @Override // androidx.webkit.InterfaceC4872c
    public InterfaceC4871b getProfile(@NonNull String str) {
        if (!C31509l.f118128c0.mo93692c()) {
            throw C31509l.m93701a();
        }
        InvocationHandler profile = this.f118092a.getProfile(str);
        if (profile != null) {
            return new C31505h((ProfileBoundaryInterface) C25966a.m76927a(ProfileBoundaryInterface.class, profile));
        }
        return null;
    }
}
