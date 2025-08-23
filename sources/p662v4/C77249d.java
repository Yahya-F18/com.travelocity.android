package p662v4;

import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalLifecycleOwner.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\b"}, m122960d2 = {"Ln0/u1;", "Landroidx/lifecycle/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "()Ln0/u1;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "lifecycle-runtime-compose_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: v4.d */
/* loaded from: classes.dex */
public final class C77249d {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC4149x> f313932a;

    /* compiled from: LocalLifecycleOwner.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/x;", "g", "()Landroidx/lifecycle/x;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v4.d$a */
    public static final class a extends Lambda implements Function0<InterfaceC4149x> {

        /* renamed from: d */
        public static final a f313933d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC4149x invoke() {
            throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
        }
    }

    static {
        Object objM122974b;
        AbstractC53500u1 abstractC53500u1;
        try {
            Result.Companion companion = Result.INSTANCE;
            ClassLoader classLoader = InterfaceC4149x.class.getClassLoader();
            Intrinsics.m123812g(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC53500u1) {
                        abstractC53500u1 = (AbstractC53500u1) objInvoke;
                    }
                } else if (annotations[i14] instanceof Deprecated) {
                    break;
                } else {
                    i14++;
                }
            }
            abstractC53500u1 = null;
            objM122974b = Result.m122974b(abstractC53500u1);
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        AbstractC53500u1<InterfaceC4149x> abstractC53500u1M167590f = (AbstractC53500u1) (Result.m122979g(objM122974b) ? null : objM122974b);
        if (abstractC53500u1M167590f == null) {
            abstractC53500u1M167590f = C53482q.m167590f(a.f313933d);
        }
        f313932a = abstractC53500u1M167590f;
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<InterfaceC4149x> m242502a() {
        return f313932a;
    }
}
