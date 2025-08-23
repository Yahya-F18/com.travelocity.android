package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84089k2;

/* compiled from: MainDispatchers.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcw3/q;", "", "factories", "Lxv3/k2;", "e", "(Lcw3/q;Ljava/util/List;)Lxv3/k2;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/k2;)Z", "", "cause", "", "errorHint", "Lcw3/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;Ljava/lang/String;)Lcw3/t;", "", "d", "()Ljava/lang/Void;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.s */
/* loaded from: classes11.dex */
public final class C20902s {
    /* renamed from: a */
    public static final C20903t m61162a(Throwable th4, String str) throws Throwable {
        if (th4 != null) {
            throw th4;
        }
        m61165d();
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public static /* synthetic */ C20903t m61163b(Throwable th4, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            th4 = null;
        }
        if ((i14 & 2) != 0) {
            str = null;
        }
        return m61162a(th4, str);
    }

    /* renamed from: c */
    public static final boolean m61164c(@NotNull AbstractC84089k2 abstractC84089k2) {
        return abstractC84089k2.mo264643E0() instanceof C20903t;
    }

    @NotNull
    /* renamed from: d */
    public static final Void m61165d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC84089k2 m61166e(@NotNull InterfaceC20900q interfaceC20900q, @NotNull List<? extends InterfaceC20900q> list) {
        try {
            return interfaceC20900q.createDispatcher(list);
        } catch (Throwable th4) {
            return m61162a(th4, interfaceC20900q.hintOnError());
        }
    }
}
