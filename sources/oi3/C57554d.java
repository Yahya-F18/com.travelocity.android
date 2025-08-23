package oi3;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.login.C18670c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p499p.C59133d;
import ti3.C72602a;

/* compiled from: CustomTab.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\u00020\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Loi3/d;", "", "", "action", "Landroid/os/Bundle;", "parameters", "<init>", "(Ljava/lang/String;Landroid/os/Bundle;)V", "Landroid/app/Activity;", "activity", "packageName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;Ljava/lang/String;)Z", "Landroid/net/Uri;", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "b", "(Landroid/net/Uri;)V", "uri", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.d */
/* loaded from: classes8.dex */
public class C57554d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Uri uri;

    /* compiled from: CustomTab.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Loi3/d$a;", "", "<init>", "()V", "", "action", "Landroid/os/Bundle;", "parameters", "Landroid/net/Uri;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroid/os/Bundle;)Landroid/net/Uri;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public Uri m179810a(@NotNull String action, Bundle parameters) {
            Intrinsics.checkNotNullParameter(action, "action");
            C57569k0 c57569k0 = C57569k0.f228819a;
            return C57569k0.m179931g(C57561g0.m179867b(), C18749v.m49453w() + "/dialog/" + action, parameters);
        }

        public Companion() {
        }
    }

    public C57554d(@NotNull String action, Bundle bundle) {
        Uri uriM179810a;
        Intrinsics.checkNotNullParameter(action, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        EnumC57584u[] enumC57584uArrValuesCustom = EnumC57584u.valuesCustom();
        ArrayList arrayList = new ArrayList(enumC57584uArrValuesCustom.length);
        for (EnumC57584u enumC57584u : enumC57584uArrValuesCustom) {
            arrayList.add(enumC57584u.getRawValue());
        }
        if (arrayList.contains(action)) {
            C57569k0 c57569k0 = C57569k0.f228819a;
            uriM179810a = C57569k0.m179931g(C57561g0.m179872g(), Intrinsics.m123821p("/dialog/", action), bundle);
        } else {
            uriM179810a = INSTANCE.m179810a(action, bundle);
        }
        this.uri = uriM179810a;
    }

    /* renamed from: a */
    public final boolean m179808a(@NotNull Activity activity, String packageName) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C59133d c59133dM185043b = new C59133d.b(C18670c.INSTANCE.m49211b()).m185043b();
            c59133dM185043b.f235130a.setPackage(packageName);
            try {
                c59133dM185043b.m185040a(activity, this.uri);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: b */
    public final void m179809b(@NotNull Uri uri) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(uri, "<set-?>");
            this.uri = uri;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
