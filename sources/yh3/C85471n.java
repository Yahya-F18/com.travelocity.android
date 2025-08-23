package yh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gi3.C30160g;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: AppEventStore.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lyh3/n;", "", "<init>", "()V", "Lyh3/a;", "accessTokenAppIdPair", "Lyh3/e0;", "appEvents", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyh3/a;Lyh3/e0;)V", "Lyh3/e;", "eventsToPersist", "b", "(Lyh3/e;)V", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.n */
/* loaded from: classes7.dex */
public final class C85471n {

    /* renamed from: a */
    @NotNull
    public static final C85471n f352789a = new C85471n();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C85471n.class.getName();

    @JvmStatic
    /* renamed from: a */
    public static final synchronized void m268565a(@NotNull C85451a accessTokenAppIdPair, @NotNull C85460e0 appEvents) {
        if (C72602a.m228783d(C85471n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            C30160g.m90010b();
            C85458d0 c85458d0M268533a = C85461f.m268533a();
            c85458d0M268533a.m268519a(accessTokenAppIdPair, appEvents.m268530d());
            C85461f.m268534b(c85458d0M268533a);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85471n.class);
        }
    }

    @JvmStatic
    /* renamed from: b */
    public static final synchronized void m268566b(@NotNull C85459e eventsToPersist) {
        if (C72602a.m228783d(C85471n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventsToPersist, "eventsToPersist");
            C30160g.m90010b();
            C85458d0 c85458d0M268533a = C85461f.m268533a();
            for (C85451a c85451a : eventsToPersist.m268526f()) {
                C85460e0 c85460e0M268523c = eventsToPersist.m268523c(c85451a);
                if (c85460e0M268523c == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                c85458d0M268533a.m268519a(c85451a, c85460e0M268523c.m268530d());
            }
            C85461f.m268534b(c85458d0M268533a);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85471n.class);
        }
    }
}
