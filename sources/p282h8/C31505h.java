package p282h8;

import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import androidx.webkit.InterfaceC4871b;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;

/* compiled from: ProfileImpl.java */
/* renamed from: h8.h */
/* loaded from: classes12.dex */
public class C31505h implements InterfaceC4871b {

    /* renamed from: a */
    public final ProfileBoundaryInterface f118090a;

    public C31505h(ProfileBoundaryInterface profileBoundaryInterface) {
        this.f118090a = profileBoundaryInterface;
    }

    @Override // androidx.webkit.InterfaceC4871b
    @NonNull
    public CookieManager getCookieManager() throws IllegalStateException {
        if (C31509l.f118128c0.mo93692c()) {
            return this.f118090a.getCookieManager();
        }
        throw C31509l.m93701a();
    }

    @Override // androidx.webkit.InterfaceC4871b
    @NonNull
    public String getName() {
        if (C31509l.f118128c0.mo93692c()) {
            return this.f118090a.getName();
        }
        throw C31509l.m93701a();
    }
}
