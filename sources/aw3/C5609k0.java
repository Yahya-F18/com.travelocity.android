package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.C20875c0;
import kotlin.C7163g;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: SharedFlow.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\r\u001a\u0004\u0018\u00010\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0011\u001a\u00020\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u001a8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"T", "", "replay", "extraBufferCapacity", "Lzv3/a;", "onBufferOverflow", "Law3/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILzv3/a;)Law3/d0;", "", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "([Ljava/lang/Object;J)Ljava/lang/Object;", "item", "", "g", "([Ljava/lang/Object;JLjava/lang/Object;)V", "Law3/i0;", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Law3/i;", "e", "(Law3/i0;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Law3/i;", "Lcw3/c0;", "Lcw3/c0;", "NO_VALUE", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.k0 */
/* loaded from: classes11.dex */
public final class C5609k0 {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final C20875c0 f29826a = new C20875c0("NO_VALUE");

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5595d0<T> m25714a(int i14, int i15, @NotNull EnumC88742a enumC88742a) {
        if (i14 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i14).toString());
        }
        if (i15 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i15).toString());
        }
        if (i14 > 0 || i15 > 0 || enumC88742a == EnumC88742a.f367004d) {
            int i16 = i15 + i14;
            if (i16 < 0) {
                i16 = Integer.MAX_VALUE;
            }
            return new C5607j0(i14, i16, enumC88742a);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC88742a).toString());
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC5595d0 m25715b(int i14, int i15, EnumC88742a enumC88742a, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        if ((i16 & 4) != 0) {
            enumC88742a = EnumC88742a.f367004d;
        }
        return m25714a(i14, i15, enumC88742a);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25718e(@NotNull InterfaceC5605i0<? extends T> interfaceC5605i0, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        return ((i14 == 0 || i14 == -3) && enumC88742a == EnumC88742a.f367004d) ? interfaceC5605i0 : new C7163g(interfaceC5605i0, coroutineContext, i14, enumC88742a);
    }

    /* renamed from: f */
    public static final Object m25719f(Object[] objArr, long j14) {
        return objArr[((int) j14) & (objArr.length - 1)];
    }

    /* renamed from: g */
    public static final void m25720g(Object[] objArr, long j14, Object obj) {
        objArr[((int) j14) & (objArr.length - 1)] = obj;
    }
}
