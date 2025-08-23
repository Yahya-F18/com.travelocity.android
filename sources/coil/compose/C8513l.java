package coil.compose;

import android.content.Context;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import coil.request.NullRequestDataException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p275h1.AbstractC31158c;
import p396l2.C42753b;
import p396l2.C42770s;
import p469o9.C57178i;
import p509p9.EnumC59715h;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a_\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001d\u001a\u00020\u001b*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010 \u001a\u00020\u001b*\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010\u001e\u001a\u0019\u0010#\u001a\u00020\"*\u00020!H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b#\u0010$\"\u001d\u0010(\u001a\u00020\u001a8\u0000X\u0080\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006)"}, m122960d2 = {"", "model", "Lo9/i;", "e", "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)Lo9/i;", "Lh1/c;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lcoil/compose/AsyncImagePainter$c;", "h", "(Lh1/c;Lh1/c;Lh1/c;)Lkotlin/jvm/functions/Function1;", "Lcoil/compose/AsyncImagePainter$c$c;", "", "onLoading", "Lcoil/compose/AsyncImagePainter$c$d;", "onSuccess", "Lcoil/compose/AsyncImagePainter$c$b;", "onError", "d", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/layout/l;", "Lp9/h;", "g", "(Landroidx/compose/ui/layout/l;)Lp9/h;", "Ll2/b;", "", OTUXParamsKeys.OT_UX_WIDTH, "b", "(JF)F", OTUXParamsKeys.OT_UX_HEIGHT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld1/m;", "Ll2/r;", PhoneLaunchActivity.TAG, "(J)J", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "ZeroConstraints", "coil-compose-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: coil.compose.l */
/* loaded from: classes12.dex */
public final class C8513l {

    /* renamed from: a */
    public static final long f43409a = C42753b.INSTANCE.m134736c(0, 0);

    /* compiled from: Utils.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcoil/compose/AsyncImagePainter$c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: coil.compose.l$a */
    public static final class a extends Lambda implements Function1<AsyncImagePainter.AbstractC8493c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Loading, Unit> f43410d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Success, Unit> f43411e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Error, Unit> f43412f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13) {
            super(1);
            this.f43410d = function1;
            this.f43411e = function12;
            this.f43412f = function13;
        }

        /* renamed from: a */
        public final void m34602a(@NotNull AsyncImagePainter.AbstractC8493c abstractC8493c) {
            Function1<AsyncImagePainter.AbstractC8493c.Error, Unit> function1;
            if (abstractC8493c instanceof AsyncImagePainter.AbstractC8493c.Loading) {
                Function1<AsyncImagePainter.AbstractC8493c.Loading, Unit> function12 = this.f43410d;
                if (function12 != null) {
                    function12.invoke(abstractC8493c);
                    return;
                }
                return;
            }
            if (abstractC8493c instanceof AsyncImagePainter.AbstractC8493c.Success) {
                Function1<AsyncImagePainter.AbstractC8493c.Success, Unit> function13 = this.f43411e;
                if (function13 != null) {
                    function13.invoke(abstractC8493c);
                    return;
                }
                return;
            }
            if (!(abstractC8493c instanceof AsyncImagePainter.AbstractC8493c.Error) || (function1 = this.f43412f) == null) {
                return;
            }
            function1.invoke(abstractC8493c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AsyncImagePainter.AbstractC8493c abstractC8493c) {
            m34602a(abstractC8493c);
            return Unit.f159932a;
        }
    }

    /* compiled from: Utils.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c;", "state", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcoil/compose/AsyncImagePainter$c;)Lcoil/compose/AsyncImagePainter$c;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: coil.compose.l$b */
    public static final class b extends Lambda implements Function1<AsyncImagePainter.AbstractC8493c, AsyncImagePainter.AbstractC8493c> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC31158c f43413d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC31158c f43414e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC31158c f43415f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC31158c abstractC31158c, AbstractC31158c abstractC31158c2, AbstractC31158c abstractC31158c3) {
            super(1);
            this.f43413d = abstractC31158c;
            this.f43414e = abstractC31158c2;
            this.f43415f = abstractC31158c3;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncImagePainter.AbstractC8493c invoke(@NotNull AsyncImagePainter.AbstractC8493c abstractC8493c) {
            if (abstractC8493c instanceof AsyncImagePainter.AbstractC8493c.Loading) {
                AbstractC31158c abstractC31158c = this.f43413d;
                AsyncImagePainter.AbstractC8493c.Loading loading = (AsyncImagePainter.AbstractC8493c.Loading) abstractC8493c;
                return abstractC31158c != null ? loading.m34543b(abstractC31158c) : loading;
            }
            boolean z14 = abstractC8493c instanceof AsyncImagePainter.AbstractC8493c.Error;
            AsyncImagePainter.AbstractC8493c abstractC8493c2 = abstractC8493c;
            if (z14) {
                AsyncImagePainter.AbstractC8493c.Error error = (AsyncImagePainter.AbstractC8493c.Error) abstractC8493c;
                if (error.getResult().getThrowable() instanceof NullRequestDataException) {
                    AbstractC31158c abstractC31158c2 = this.f43414e;
                    abstractC8493c2 = error;
                    if (abstractC31158c2 != null) {
                        return AsyncImagePainter.AbstractC8493c.Error.m34540c(error, abstractC31158c2, null, 2, null);
                    }
                } else {
                    AbstractC31158c abstractC31158c3 = this.f43415f;
                    abstractC8493c2 = error;
                    if (abstractC31158c3 != null) {
                        return AsyncImagePainter.AbstractC8493c.Error.m34540c(error, abstractC31158c3, null, 2, null);
                    }
                }
            }
            return abstractC8493c2;
        }
    }

    /* renamed from: a */
    public static final float m34594a(long j14, float f14) {
        return C41123b.m123978p(f14, C42753b.m134728m(j14), C42753b.m134726k(j14));
    }

    /* renamed from: b */
    public static final float m34595b(long j14, float f14) {
        return C41123b.m123978p(f14, C42753b.m134729n(j14), C42753b.m134727l(j14));
    }

    /* renamed from: c */
    public static final long m34596c() {
        return f43409a;
    }

    /* renamed from: d */
    public static final Function1<AsyncImagePainter.AbstractC8493c, Unit> m34597d(Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13) {
        if (function1 == null && function12 == null && function13 == null) {
            return null;
        }
        return new a(function1, function12, function13);
    }

    @NotNull
    /* renamed from: e */
    public static final C57178i m34598e(Object obj, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1151830858, i14, -1, "coil.compose.requestOf (Utils.kt:21)");
        }
        return obj instanceof C57178i ? (C57178i) obj : new C57178i.a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(obj).m178252a();
    }

    /* renamed from: f */
    public static final long m34599f(long j14) {
        return C42770s.m134851a(C38171b.m114355d(C21067m.m61968i(j14)), C38171b.m114355d(C21067m.m61966g(j14)));
    }

    @NotNull
    /* renamed from: g */
    public static final EnumC59715h m34600g(@NotNull InterfaceC3323l interfaceC3323l) {
        InterfaceC3323l.Companion companion = InterfaceC3323l.INSTANCE;
        return Intrinsics.m123810e(interfaceC3323l, companion.m14107e()) ? true : Intrinsics.m123810e(interfaceC3323l, companion.m14108f()) ? EnumC59715h.FIT : EnumC59715h.FILL;
    }

    @NotNull
    /* renamed from: h */
    public static final Function1<AsyncImagePainter.AbstractC8493c, AsyncImagePainter.AbstractC8493c> m34601h(AbstractC31158c abstractC31158c, AbstractC31158c abstractC31158c2, AbstractC31158c abstractC31158c3) {
        return (abstractC31158c == null && abstractC31158c2 == null && abstractC31158c3 == null) ? AsyncImagePainter.INSTANCE.m34538a() : new b(abstractC31158c, abstractC31158c3, abstractC31158c2);
    }
}
