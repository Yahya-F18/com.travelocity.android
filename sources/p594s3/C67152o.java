package p594s3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CredentialProviderFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0011\u001a\u0004\u0018\u00010\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\b8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010#R.\u0010'\u001a\u0004\u0018\u00010\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\b8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010 \u001a\u0004\b%\u0010\f\"\u0004\b&\u0010#¨\u0006("}, m122960d2 = {"Ls3/o;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "shouldFallbackToPreU", "Ls3/n;", "b", "(Z)Ls3/n;", PhoneLaunchActivity.TAG, "()Ls3/n;", "e", "", "", "classNames", "d", "(Ljava/util/List;Landroid/content/Context;)Ls3/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ljava/util/List;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "<set-?>", "Z", "getTestMode", "()Z", "setTestMode", "(Z)V", "testMode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls3/n;", "getTestPostUProvider", "setTestPostUProvider", "(Ls3/n;)V", "testPostUProvider", "getTestPreUProvider", "setTestPreUProvider", "testPreUProvider", "credentials_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s3.o */
/* loaded from: classes.dex */
public final class C67152o {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean testMode;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC67150n testPostUProvider;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC67150n testPreUProvider;

    public C67152o(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC67150n m210513c(C67152o c67152o, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return c67152o.m210515b(z14);
    }

    /* renamed from: a */
    public final List<String> m210514a(Context context) throws PackageManager.NameNotFoundException {
        String string;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            Intrinsics.checkNotNullExpressionValue(serviceInfoArr, "packageInfo.services");
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        return CollectionsKt.m123352q1(arrayList);
    }

    /* renamed from: b */
    public final InterfaceC67150n m210515b(boolean shouldFallbackToPreU) {
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 34) {
            InterfaceC67150n interfaceC67150nM210517e = m210517e();
            return (interfaceC67150nM210517e == null && shouldFallbackToPreU) ? m210518f() : interfaceC67150nM210517e;
        }
        if (i14 <= 33) {
            return m210518f();
        }
        return null;
    }

    /* renamed from: d */
    public final InterfaceC67150n m210516d(List<String> classNames, Context context) {
        Iterator<String> it = classNames.iterator();
        InterfaceC67150n interfaceC67150n = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName(it.next()).getConstructor(Context.class).newInstance(context);
                Intrinsics.m123813h(objNewInstance, "null cannot be cast to non-null type androidx.credentials.CredentialProvider");
                InterfaceC67150n interfaceC67150n2 = (InterfaceC67150n) objNewInstance;
                if (!interfaceC67150n2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (interfaceC67150n != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    interfaceC67150n = interfaceC67150n2;
                }
            } catch (Throwable unused) {
            }
        }
        return interfaceC67150n;
    }

    /* renamed from: e */
    public final InterfaceC67150n m210517e() {
        if (!this.testMode) {
            C67143j0 c67143j0 = new C67143j0(this.context);
            if (c67143j0.isAvailableOnDevice()) {
                return c67143j0;
            }
            return null;
        }
        InterfaceC67150n interfaceC67150n = this.testPostUProvider;
        if (interfaceC67150n == null) {
            return null;
        }
        Intrinsics.m123812g(interfaceC67150n);
        if (interfaceC67150n.isAvailableOnDevice()) {
            return this.testPostUProvider;
        }
        return null;
    }

    /* renamed from: f */
    public final InterfaceC67150n m210518f() throws PackageManager.NameNotFoundException {
        if (!this.testMode) {
            List<String> listM210514a = m210514a(this.context);
            if (listM210514a.isEmpty()) {
                return null;
            }
            return m210516d(listM210514a, this.context);
        }
        InterfaceC67150n interfaceC67150n = this.testPreUProvider;
        if (interfaceC67150n == null) {
            return null;
        }
        Intrinsics.m123812g(interfaceC67150n);
        if (interfaceC67150n.isAvailableOnDevice()) {
            return this.testPreUProvider;
        }
        return null;
    }
}
