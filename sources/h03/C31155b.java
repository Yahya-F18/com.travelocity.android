package h03;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i03.EnumC33468f;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p730x7.C81741b;
import p730x7.SharedPreferencesC81740a;
import v03.C77013s;
import v03.InterfaceC77012r;

/* compiled from: SharedPreferencesProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lh03/b;", "Lh03/a;", "Lv03/r;", "telemetryProvider", "<init>", "(Lv03/r;)V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "Lv03/r;", "", "b", "Ljava/lang/String;", "storageFile", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: h03.b */
/* loaded from: classes2.dex */
public final class C31155b implements InterfaceC31154a {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC77012r telemetryProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String storageFile = "universal-login-preferences";

    public C31155b(InterfaceC77012r interfaceC77012r) {
        this.telemetryProvider = interfaceC77012r;
    }

    @Override // h03.InterfaceC31154a
    @NotNull
    /* renamed from: a */
    public SharedPreferences mo92903a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strM258869c = C81741b.m258869c(C81741b.f337993a);
            Intrinsics.checkNotNullExpressionValue(strM258869c, "getOrCreate(...)");
            SharedPreferences sharedPreferencesM258854a = SharedPreferencesC81740a.m258854a(this.storageFile, strM258869c, context, SharedPreferencesC81740a.d.AES256_SIV, SharedPreferencesC81740a.e.AES256_GCM);
            Intrinsics.m123812g(sharedPreferencesM258854a);
            return sharedPreferencesM258854a;
        } catch (KeyStoreException e14) {
            InterfaceC77012r interfaceC77012r = this.telemetryProvider;
            if (interfaceC77012r != null) {
                C77013s.m241398a(interfaceC77012r, EnumC33468f.f126335h.m99209b(e14));
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(this.storageFile, 0);
            Intrinsics.m123812g(sharedPreferences);
            return sharedPreferences;
        } catch (GeneralSecurityException e15) {
            InterfaceC77012r interfaceC77012r2 = this.telemetryProvider;
            if (interfaceC77012r2 != null) {
                C77013s.m241398a(interfaceC77012r2, EnumC33468f.f126336i.m99209b(e15));
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(this.storageFile, 0);
            Intrinsics.m123812g(sharedPreferences2);
            return sharedPreferences2;
        } catch (Exception e16) {
            InterfaceC77012r interfaceC77012r3 = this.telemetryProvider;
            if (interfaceC77012r3 != null) {
                C77013s.m241398a(interfaceC77012r3, EnumC33468f.f126337j.m99209b(e16));
            }
            SharedPreferences sharedPreferences3 = context.getSharedPreferences(this.storageFile, 0);
            Intrinsics.m123812g(sharedPreferences3);
            return sharedPreferences3;
        }
    }
}
