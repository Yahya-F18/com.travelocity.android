package coil.compose;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.p019ui.graphics.C3177h;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import coil.request.SuccessResult;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import hk3.C32336a;
import io.ably.lib.transport.Defaults;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.Function;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p265g9.InterfaceC29139e;
import p275h1.AbstractC31158c;
import p275h1.C31156a;
import p275h1.ColorPainter;
import p469o9.AbstractC57179j;
import p469o9.C57175f;
import p469o9.C57178i;
import p509p9.EnumC59712e;
import p509p9.InterfaceC59717j;
import p509p9.Size;
import p532q9.InterfaceC62110a;
import p600s9.C68083a;
import p600s9.InterfaceC68085c;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;

/* compiled from: AsyncImagePainter.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 p2\u00020\u00012\u00020\u0002:\u0002)'B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u000e*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0001*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\t*\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u000bJ\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u000bJ\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u000bR\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b2\u00103R/\u0010<\u001a\u0004\u0018\u00010\u00012\b\u00105\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R+\u0010!\u001a\u00020 2\u0006\u00105\u001a\u00020 8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u00107\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R/\u0010&\u001a\u0004\u0018\u00010%2\b\u00105\u001a\u0004\u0018\u00010%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bA\u00107\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010J\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bG\u0010H\"\u0004\bI\u0010\u0011R(\u0010N\u001a\u0004\u0018\u00010\u00012\b\u0010F\u001a\u0004\u0018\u00010\u00018\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bK\u0010L\"\u0004\bM\u0010;R.\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR0\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR\"\u0010b\u001a\u00020[8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR+\u0010i\u001a\u00020c8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\n\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010o\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR+\u0010s\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\bp\u0010q\"\u0004\br\u0010\u0011R+\u0010\u0004\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00038F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u00107\u001a\u0004\bu\u0010v\"\u0004\bd\u0010wR+\u0010\u0006\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00107\u001a\u0004\bt\u0010x\"\u0004\by\u0010zR\u001d\u0010|\u001a\u0002018VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b2\u0010{\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006}"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter;", "Lh1/c;", "Ln0/d2;", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "Lg9/e;", "imageLoader", "<init>", "(Lo9/i;Lg9/e;)V", "", "t", "()V", "P", "(Lo9/i;)Lo9/i;", "Lcoil/compose/AsyncImagePainter$c;", "input", "Q", "(Lcoil/compose/AsyncImagePainter$c;)V", "previous", "current", "Lcoil/compose/c;", "z", "(Lcoil/compose/AsyncImagePainter$c;Lcoil/compose/AsyncImagePainter$c;)Lcoil/compose/c;", "Lo9/j;", "O", "(Lo9/j;)Lcoil/compose/AsyncImagePainter$c;", "Landroid/graphics/drawable/Drawable;", "N", "(Landroid/graphics/drawable/Drawable;)Lh1/c;", "Lf1/f;", "m", "(Lf1/f;)V", "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/j0;)Z", "b", PhoneLaunchActivity.TAG, "e", "Lxv3/o0;", "j", "Lxv3/o0;", "rememberScope", "Law3/e0;", "Ld1/m;", "k", "Law3/e0;", "drawSize", "<set-?>", "l", "Ln0/i1;", "x", "()Lh1/c;", "G", "(Lh1/c;)V", PlaceTypes.PAINTER, "u", "()F", "A", "(F)V", "n", Defaults.ABLY_VERSION_PARAM, "()Landroidx/compose/ui/graphics/j0;", "B", "(Landroidx/compose/ui/graphics/j0;)V", "value", "o", "Lcoil/compose/AsyncImagePainter$c;", "M", "_state", "p", "Lh1/c;", "L", "_painter", "Lkotlin/Function1;", "q", "Lkotlin/jvm/functions/Function1;", "getTransform$coil_compose_base_release", "()Lkotlin/jvm/functions/Function1;", "K", "(Lkotlin/jvm/functions/Function1;)V", "transform", "r", "getOnState$coil_compose_base_release", "F", "onState", "Landroidx/compose/ui/layout/l;", "s", "Landroidx/compose/ui/layout/l;", "getContentScale$coil_compose_base_release", "()Landroidx/compose/ui/layout/l;", "C", "(Landroidx/compose/ui/layout/l;)V", "contentScale", "Landroidx/compose/ui/graphics/u0;", "I", "getFilterQuality-f-v9h1I$coil_compose_base_release", "()I", "D", "(I)V", "filterQuality", "Z", "isPreview$coil_compose_base_release", "()Z", "H", "(Z)V", "isPreview", "y", "()Lcoil/compose/AsyncImagePainter$c;", "J", "state", "w", "getRequest", "()Lo9/i;", "(Lo9/i;)V", "()Lg9/e;", "E", "(Lg9/e;)V", "()J", "intrinsicSize", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class AsyncImagePainter extends AbstractC31158c implements InterfaceC53425d2 {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: z */
    @NotNull
    public static final Function1<AbstractC8493c, AbstractC8493c> f43252z = C8491a.f43268d;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC84103o0 rememberScope;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<C21067m> drawSize = C5629u0.m25784a(C21067m.m61962c(C21067m.INSTANCE.m61975b()));

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 painter = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 alpha = C53513x2.m167685f(Float.valueOf(1.0f), null, 2, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 colorFilter = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public AbstractC8493c _state;

    /* renamed from: p, reason: from kotlin metadata */
    public AbstractC31158c _painter;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Function1<? super AbstractC8493c, ? extends AbstractC8493c> transform;

    /* renamed from: r, reason: from kotlin metadata */
    public Function1<? super AbstractC8493c, Unit> onState;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3323l contentScale;

    /* renamed from: t, reason: from kotlin metadata */
    public int filterQuality;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isPreview;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 state;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 request;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 imageLoader;

    /* compiled from: AsyncImagePainter.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$b;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcoil/compose/AsyncImagePainter$c;", "DefaultTransform", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/jvm/functions/Function1;", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.AsyncImagePainter$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Function1<AbstractC8493c, AbstractC8493c> m34538a() {
            return AsyncImagePainter.f43252z;
        }

        public Companion() {
        }
    }

    /* compiled from: AsyncImagePainter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0005\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c;", "", "<init>", "()V", "Lh1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lh1/c;", PlaceTypes.PAINTER, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lcoil/compose/AsyncImagePainter$c$a;", "Lcoil/compose/AsyncImagePainter$c$b;", "Lcoil/compose/AsyncImagePainter$c$c;", "Lcoil/compose/AsyncImagePainter$c$d;", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.AsyncImagePainter$c */
    public static abstract class AbstractC8493c {

        /* compiled from: AsyncImagePainter.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c$a;", "Lcoil/compose/AsyncImagePainter$c;", "<init>", "()V", "Lh1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lh1/c;", PlaceTypes.PAINTER, "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: coil.compose.AsyncImagePainter$c$a */
        public static final class a extends AbstractC8493c {

            /* renamed from: a */
            @NotNull
            public static final a f43269a = new a();

            public a() {
                super(null);
            }

            @Override // coil.compose.AsyncImagePainter.AbstractC8493c
            /* renamed from: a */
            public AbstractC31158c getPainter() {
                return null;
            }
        }

        /* compiled from: AsyncImagePainter.kt */
        @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c$b;", "Lcoil/compose/AsyncImagePainter$c;", "Lh1/c;", PlaceTypes.PAINTER, "Lo9/f;", "result", "<init>", "(Lh1/c;Lo9/f;)V", "b", "(Lh1/c;Lo9/f;)Lcoil/compose/AsyncImagePainter$c$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh1/c;", "()Lh1/c;", "Lo9/f;", "d", "()Lo9/f;", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: coil.compose.AsyncImagePainter$c$b, reason: from toString */
        public static final /* data */ class Error extends AbstractC8493c {

            /* renamed from: a, reason: from kotlin metadata */
            public final AbstractC31158c painter;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final C57175f result;

            public Error(AbstractC31158c abstractC31158c, @NotNull C57175f c57175f) {
                super(null);
                this.painter = abstractC31158c;
                this.result = c57175f;
            }

            /* renamed from: c */
            public static /* synthetic */ Error m34540c(Error error, AbstractC31158c abstractC31158c, C57175f c57175f, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    abstractC31158c = error.getPainter();
                }
                if ((i14 & 2) != 0) {
                    c57175f = error.result;
                }
                return error.m34541b(abstractC31158c, c57175f);
            }

            @Override // coil.compose.AsyncImagePainter.AbstractC8493c
            /* renamed from: a, reason: from getter */
            public AbstractC31158c getPainter() {
                return this.painter;
            }

            @NotNull
            /* renamed from: b */
            public final Error m34541b(AbstractC31158c painter, @NotNull C57175f result) {
                return new Error(painter, result);
            }

            @NotNull
            /* renamed from: d, reason: from getter */
            public final C57175f getResult() {
                return this.result;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.m123810e(getPainter(), error.getPainter()) && Intrinsics.m123810e(this.result, error.result);
            }

            public int hashCode() {
                return ((getPainter() == null ? 0 : getPainter().hashCode()) * 31) + this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(painter=" + getPainter() + ", result=" + this.result + ')';
            }
        }

        /* compiled from: AsyncImagePainter.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c$c;", "Lcoil/compose/AsyncImagePainter$c;", "Lh1/c;", PlaceTypes.PAINTER, "<init>", "(Lh1/c;)V", "b", "(Lh1/c;)Lcoil/compose/AsyncImagePainter$c$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh1/c;", "()Lh1/c;", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: coil.compose.AsyncImagePainter$c$c, reason: from toString */
        public static final /* data */ class Loading extends AbstractC8493c {

            /* renamed from: a, reason: from kotlin metadata */
            public final AbstractC31158c painter;

            public Loading(AbstractC31158c abstractC31158c) {
                super(null);
                this.painter = abstractC31158c;
            }

            @Override // coil.compose.AsyncImagePainter.AbstractC8493c
            /* renamed from: a, reason: from getter */
            public AbstractC31158c getPainter() {
                return this.painter;
            }

            @NotNull
            /* renamed from: b */
            public final Loading m34543b(AbstractC31158c painter) {
                return new Loading(painter);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.m123810e(getPainter(), ((Loading) other).getPainter());
            }

            public int hashCode() {
                if (getPainter() == null) {
                    return 0;
                }
                return getPainter().hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(painter=" + getPainter() + ')';
            }
        }

        /* compiled from: AsyncImagePainter.kt */
        @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c$d;", "Lcoil/compose/AsyncImagePainter$c;", "Lh1/c;", PlaceTypes.PAINTER, "Lcoil/request/SuccessResult;", "result", "<init>", "(Lh1/c;Lcoil/request/SuccessResult;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh1/c;", "()Lh1/c;", "b", "Lcoil/request/SuccessResult;", "()Lcoil/request/SuccessResult;", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: coil.compose.AsyncImagePainter$c$d, reason: from toString */
        public static final /* data */ class Success extends AbstractC8493c {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final AbstractC31158c painter;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final SuccessResult result;

            public Success(@NotNull AbstractC31158c abstractC31158c, @NotNull SuccessResult successResult) {
                super(null);
                this.painter = abstractC31158c;
                this.result = successResult;
            }

            @Override // coil.compose.AsyncImagePainter.AbstractC8493c
            @NotNull
            /* renamed from: a, reason: from getter */
            public AbstractC31158c getPainter() {
                return this.painter;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final SuccessResult getResult() {
                return this.result;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.m123810e(getPainter(), success.getPainter()) && Intrinsics.m123810e(this.result, success.result);
            }

            public int hashCode() {
                return (getPainter().hashCode() * 31) + this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(painter=" + getPainter() + ", result=" + this.result + ')';
            }
        }

        public /* synthetic */ AbstractC8493c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public abstract AbstractC31158c getPainter();

        public AbstractC8493c() {
        }
    }

    /* compiled from: AsyncImagePainter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.compose.AsyncImagePainter$onRemembered$1", m123675f = "AsyncImagePainter.kt", m123676l = {246}, m123677m = "invokeSuspend")
    /* renamed from: coil.compose.AsyncImagePainter$d */
    public static final class C8494d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f43275d;

        /* compiled from: AsyncImagePainter.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lo9/i;", "g", "()Lo9/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: coil.compose.AsyncImagePainter$d$a */
        public static final class a extends Lambda implements Function0<C57178i> {

            /* renamed from: d */
            public final /* synthetic */ AsyncImagePainter f43277d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AsyncImagePainter asyncImagePainter) {
                super(0);
                this.f43277d = asyncImagePainter;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final C57178i invoke() {
                return this.f43277d.getRequest();
            }
        }

        /* compiled from: AsyncImagePainter.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lo9/i;", "it", "Lcoil/compose/AsyncImagePainter$c;", "<anonymous>", "(Lo9/i;)Lcoil/compose/AsyncImagePainter$c;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "coil.compose.AsyncImagePainter$onRemembered$1$2", m123675f = "AsyncImagePainter.kt", m123676l = {245}, m123677m = "invokeSuspend")
        /* renamed from: coil.compose.AsyncImagePainter$d$b */
        public static final class b extends SuspendLambda implements Function2<C57178i, Continuation<? super AbstractC8493c>, Object> {

            /* renamed from: d */
            public Object f43278d;

            /* renamed from: e */
            public int f43279e;

            /* renamed from: f */
            public final /* synthetic */ AsyncImagePainter f43280f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AsyncImagePainter asyncImagePainter, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f43280f = asyncImagePainter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f43280f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                AsyncImagePainter asyncImagePainter;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f43279e;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    AsyncImagePainter asyncImagePainter2 = this.f43280f;
                    InterfaceC29139e interfaceC29139eM34534w = asyncImagePainter2.m34534w();
                    AsyncImagePainter asyncImagePainter3 = this.f43280f;
                    C57178i c57178iM34532P = asyncImagePainter3.m34532P(asyncImagePainter3.getRequest());
                    this.f43278d = asyncImagePainter2;
                    this.f43279e = 1;
                    Object objMo86754a = interfaceC29139eM34534w.mo86754a(c57178iM34532P, this);
                    if (objMo86754a == objM68194g) {
                        return objM68194g;
                    }
                    obj = objMo86754a;
                    asyncImagePainter = asyncImagePainter2;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    asyncImagePainter = (AsyncImagePainter) this.f43278d;
                    ResultKt.m122984b(obj);
                }
                return asyncImagePainter.m34531O((AbstractC57179j) obj);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull C57178i c57178i, Continuation<? super AbstractC8493c> continuation) {
                return ((b) create(c57178i, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AsyncImagePainter.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: coil.compose.AsyncImagePainter$d$c */
        public /* synthetic */ class c implements InterfaceC5606j, FunctionAdapter {

            /* renamed from: d */
            public final /* synthetic */ AsyncImagePainter f43281d;

            public c(AsyncImagePainter asyncImagePainter) {
                this.f43281d = asyncImagePainter;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull AbstractC8493c abstractC8493c, @NotNull Continuation<? super Unit> continuation) {
                Object objM34546n = C8494d.m34546n(this.f43281d, abstractC8493c, continuation);
                return objM34546n == C23268a.m68194g() ? objM34546n : Unit.f159932a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            @NotNull
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.f43281d, AsyncImagePainter.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        public C8494d(Continuation<? super C8494d> continuation) {
            super(2, continuation);
        }

        /* renamed from: n */
        public static final /* synthetic */ Object m34546n(AsyncImagePainter asyncImagePainter, AbstractC8493c abstractC8493c, Continuation continuation) {
            asyncImagePainter.m34533Q(abstractC8493c);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AsyncImagePainter.this.new C8494d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f43275d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25665P = C5608k.m25665P(C53493s2.m167632s(new a(AsyncImagePainter.this)), new b(AsyncImagePainter.this, null));
                c cVar = new c(AsyncImagePainter.this);
                this.f43275d = 1;
                if (interfaceC5604iM25665P.collect(cVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8494d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AsyncImagePainter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lp9/i;", "<anonymous>", "()Lp9/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: coil.compose.AsyncImagePainter$f */
    public static final class C8496f implements InterfaceC59717j {

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: coil.compose.AsyncImagePainter$f$a */
        public static final class a implements InterfaceC5604i<Size> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f43284d;

            /* compiled from: Emitters.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: coil.compose.AsyncImagePainter$f$a$a, reason: collision with other inner class name */
            public static final class C89362a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f43285d;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2", m123675f = "AsyncImagePainter.kt", m123676l = {225}, m123677m = "emit")
                @SourceDebugExtension
                /* renamed from: coil.compose.AsyncImagePainter$f$a$a$a, reason: collision with other inner class name */
                public static final class C89363a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f43286d;

                    /* renamed from: e */
                    public int f43287e;

                    public C89363a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f43286d = obj;
                        this.f43287e |= Integer.MIN_VALUE;
                        return C89362a.this.emit(null, this);
                    }
                }

                public C89362a(InterfaceC5606j interfaceC5606j) {
                    this.f43285d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof coil.compose.AsyncImagePainter.C8496f.a.C89362a.C89363a
                        if (r0 == 0) goto L13
                        r0 = r6
                        coil.compose.AsyncImagePainter$f$a$a$a r0 = (coil.compose.AsyncImagePainter.C8496f.a.C89362a.C89363a) r0
                        int r1 = r0.f43287e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f43287e = r1
                        goto L18
                    L13:
                        coil.compose.AsyncImagePainter$f$a$a$a r0 = new coil.compose.AsyncImagePainter$f$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f43286d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f43287e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f43285d
                        d1.m r5 = (p165d1.C21067m) r5
                        long r5 = r5.getPackedValue()
                        p9.i r5 = coil.compose.C8501a.m34556b(r5)
                        if (r5 == 0) goto L4b
                        r0.f43287e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4b
                        return r1
                    L4b:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: coil.compose.AsyncImagePainter.C8496f.a.C89362a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(InterfaceC5604i interfaceC5604i) {
                this.f43284d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j<? super Size> interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f43284d.collect(new C89362a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        public C8496f() {
        }

        @Override // p509p9.InterfaceC59717j
        public final Object size(@NotNull Continuation<? super Size> continuation) {
            return C5608k.m25653D(new a(AsyncImagePainter.this.drawSize), continuation);
        }
    }

    public AsyncImagePainter(@NotNull C57178i c57178i, @NotNull InterfaceC29139e interfaceC29139e) {
        AbstractC8493c.a aVar = AbstractC8493c.a.f43269a;
        this._state = aVar;
        this.transform = f43252z;
        this.contentScale = InterfaceC3323l.INSTANCE.m14107e();
        this.filterQuality = InterfaceC26244f.INSTANCE.m77897b();
        this.state = C53513x2.m167685f(aVar, null, 2, null);
        this.request = C53513x2.m167685f(c57178i, null, 2, null);
        this.imageLoader = C53513x2.m167685f(interfaceC29139e, null, 2, null);
    }

    /* renamed from: A */
    private final void m34507A(float f14) {
        this.alpha.setValue(Float.valueOf(f14));
    }

    /* renamed from: B */
    private final void m34508B(C3186j0 c3186j0) {
        this.colorFilter.setValue(c3186j0);
    }

    /* renamed from: G */
    private final void m34509G(AbstractC31158c abstractC31158c) {
        this.painter.setValue(abstractC31158c);
    }

    /* renamed from: t */
    private final void m34516t() {
        InterfaceC84103o0 interfaceC84103o0 = this.rememberScope;
        if (interfaceC84103o0 != null) {
            C84107p0.m264717d(interfaceC84103o0, null, 1, null);
        }
        this.rememberScope = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    private final float m34517u() {
        return ((Number) this.alpha.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    private final C3186j0 m34518v() {
        return (C3186j0) this.colorFilter.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    private final AbstractC31158c m34519x() {
        return (AbstractC31158c) this.painter.getValue();
    }

    /* renamed from: C */
    public final void m34520C(@NotNull InterfaceC3323l interfaceC3323l) {
        this.contentScale = interfaceC3323l;
    }

    /* renamed from: D */
    public final void m34521D(int i14) {
        this.filterQuality = i14;
    }

    /* renamed from: E */
    public final void m34522E(@NotNull InterfaceC29139e interfaceC29139e) {
        this.imageLoader.setValue(interfaceC29139e);
    }

    /* renamed from: F */
    public final void m34523F(Function1<? super AbstractC8493c, Unit> function1) {
        this.onState = function1;
    }

    /* renamed from: H */
    public final void m34524H(boolean z14) {
        this.isPreview = z14;
    }

    /* renamed from: I */
    public final void m34525I(@NotNull C57178i c57178i) {
        this.request.setValue(c57178i);
    }

    /* renamed from: J */
    public final void m34526J(AbstractC8493c abstractC8493c) {
        this.state.setValue(abstractC8493c);
    }

    /* renamed from: K */
    public final void m34527K(@NotNull Function1<? super AbstractC8493c, ? extends AbstractC8493c> function1) {
        this.transform = function1;
    }

    /* renamed from: L */
    public final void m34528L(AbstractC31158c abstractC31158c) {
        this._painter = abstractC31158c;
        m34509G(abstractC31158c);
    }

    /* renamed from: M */
    public final void m34529M(AbstractC8493c abstractC8493c) {
        this._state = abstractC8493c;
        m34526J(abstractC8493c);
    }

    /* renamed from: N */
    public final AbstractC31158c m34530N(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? C31156a.m92905b(C3177h.m13343c(((BitmapDrawable) drawable).getBitmap()), 0L, 0L, this.filterQuality, 6, null) : drawable instanceof ColorDrawable ? new ColorPainter(ColorKt.Color(((ColorDrawable) drawable).getColor()), null) : new C32336a(drawable.mutate());
    }

    /* renamed from: O */
    public final AbstractC8493c m34531O(AbstractC57179j abstractC57179j) {
        if (abstractC57179j instanceof SuccessResult) {
            SuccessResult successResult = (SuccessResult) abstractC57179j;
            return new AbstractC8493c.Success(m34530N(successResult.getDrawable()), successResult);
        }
        if (!(abstractC57179j instanceof C57175f)) {
            throw new NoWhenBranchMatchedException();
        }
        Drawable drawable = abstractC57179j.getDrawable();
        return new AbstractC8493c.Error(drawable != null ? m34530N(drawable) : null, (C57175f) abstractC57179j);
    }

    /* renamed from: P */
    public final C57178i m34532P(C57178i request) {
        C57178i.a aVarM178250A = C57178i.m178206R(request, null, 1, null).m178250A(new C8495e());
        if (request.getDefined().getSizeResolver() == null) {
            aVarM178250A.m178277z(new C8496f());
        }
        if (request.getDefined().getScale() == null) {
            aVarM178250A.m178273v(C8513l.m34600g(this.contentScale));
        }
        if (request.getDefined().getPrecision() != EnumC59712e.EXACT) {
            aVarM178250A.m178267p(EnumC59712e.INEXACT);
        }
        return aVarM178250A.m178252a();
    }

    /* renamed from: Q */
    public final void m34533Q(AbstractC8493c input) {
        AbstractC8493c abstractC8493c = this._state;
        AbstractC8493c abstractC8493cInvoke = this.transform.invoke(input);
        m34529M(abstractC8493cInvoke);
        AbstractC31158c abstractC31158cM34536z = m34536z(abstractC8493c, abstractC8493cInvoke);
        if (abstractC31158cM34536z == null) {
            abstractC31158cM34536z = abstractC8493cInvoke.getPainter();
        }
        m34528L(abstractC31158cM34536z);
        if (this.rememberScope != null && abstractC8493c.getPainter() != abstractC8493cInvoke.getPainter()) {
            Object painter = abstractC8493c.getPainter();
            InterfaceC53425d2 interfaceC53425d2 = painter instanceof InterfaceC53425d2 ? (InterfaceC53425d2) painter : null;
            if (interfaceC53425d2 != null) {
                interfaceC53425d2.mo6437f();
            }
            Object painter2 = abstractC8493cInvoke.getPainter();
            InterfaceC53425d2 interfaceC53425d22 = painter2 instanceof InterfaceC53425d2 ? (InterfaceC53425d2) painter2 : null;
            if (interfaceC53425d22 != null) {
                interfaceC53425d22.mo6433b();
            }
        }
        Function1<? super AbstractC8493c, Unit> function1 = this.onState;
        if (function1 != null) {
            function1.invoke(abstractC8493cInvoke);
        }
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: a */
    public boolean mo13531a(float alpha) {
        m34507A(alpha);
        return true;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        if (this.rememberScope != null) {
            return;
        }
        InterfaceC84103o0 interfaceC84103o0M264714a = C84107p0.m264714a(C84137w2.m264752b(null, 1, null).plus(C84060e1.m264496c().mo270681K0()));
        this.rememberScope = interfaceC84103o0M264714a;
        Object obj = this._painter;
        InterfaceC53425d2 interfaceC53425d2 = obj instanceof InterfaceC53425d2 ? (InterfaceC53425d2) obj : null;
        if (interfaceC53425d2 != null) {
            interfaceC53425d2.mo6433b();
        }
        if (!this.isPreview) {
            C84086k.m264625d(interfaceC84103o0M264714a, null, null, new C8494d(null), 3, null);
        } else {
            Drawable drawableM178218F = C57178i.m178206R(getRequest(), null, 1, null).m178257f(m34534w().getDefaults()).m178252a().m178218F();
            m34533Q(new AbstractC8493c.Loading(drawableM178218F != null ? m34530N(drawableM178218F) : null));
        }
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: c */
    public boolean mo13532c(C3186j0 colorFilter) {
        m34508B(colorFilter);
        return true;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
        m34516t();
        Object obj = this._painter;
        InterfaceC53425d2 interfaceC53425d2 = obj instanceof InterfaceC53425d2 ? (InterfaceC53425d2) obj : null;
        if (interfaceC53425d2 != null) {
            interfaceC53425d2.mo6436e();
        }
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        m34516t();
        Object obj = this._painter;
        InterfaceC53425d2 interfaceC53425d2 = obj instanceof InterfaceC53425d2 ? (InterfaceC53425d2) obj : null;
        if (interfaceC53425d2 != null) {
            interfaceC53425d2.mo6437f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final C57178i getRequest() {
        return (C57178i) this.request.getValue();
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: k */
    public long getIntrinsicSize() {
        AbstractC31158c abstractC31158cM34519x = m34519x();
        return abstractC31158cM34519x != null ? abstractC31158cM34519x.getIntrinsicSize() : C21067m.INSTANCE.m61974a();
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: m */
    public void mo13534m(@NotNull InterfaceC26244f interfaceC26244f) {
        this.drawSize.setValue(C21067m.m61962c(interfaceC26244f.mo77893d()));
        AbstractC31158c abstractC31158cM34519x = m34519x();
        if (abstractC31158cM34519x != null) {
            abstractC31158cM34519x.m92910j(interfaceC26244f, interfaceC26244f.mo77893d(), m34517u(), m34518v());
        }
    }

    @NotNull
    /* renamed from: w */
    public final InterfaceC29139e m34534w() {
        return (InterfaceC29139e) this.imageLoader.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: y */
    public final AbstractC8493c m34535y() {
        return (AbstractC8493c) this.state.getValue();
    }

    /* renamed from: z */
    public final C8504c m34536z(AbstractC8493c previous, AbstractC8493c current) {
        AbstractC57179j result;
        if (!(current instanceof AbstractC8493c.Success)) {
            if (current instanceof AbstractC8493c.Error) {
                result = ((AbstractC8493c.Error) current).getResult();
            }
            return null;
        }
        result = ((AbstractC8493c.Success) current).getResult();
        InterfaceC68085c interfaceC68085cMo213703a = result.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String().getTransitionFactory().mo213703a(C8501a.f43301a, result);
        if (interfaceC68085cMo213703a instanceof C68083a) {
            C68083a c68083a = (C68083a) interfaceC68085cMo213703a;
            return new C8504c(previous instanceof AbstractC8493c.Loading ? previous.getPainter() : null, current.getPainter(), this.contentScale, c68083a.getDurationMillis(), ((result instanceof SuccessResult) && ((SuccessResult) result).getIsPlaceholderCached()) ? false : true, c68083a.getPreferExactIntrinsicSize());
        }
        return null;
    }

    /* compiled from: AsyncImagePainter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcoil/compose/AsyncImagePainter$c;)Lcoil/compose/AsyncImagePainter$c;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: coil.compose.AsyncImagePainter$a */
    public static final class C8491a extends Lambda implements Function1<AbstractC8493c, AbstractC8493c> {

        /* renamed from: d */
        public static final C8491a f43268d = new C8491a();

        public C8491a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC8493c invoke(@NotNull AbstractC8493c abstractC8493c) {
            return abstractC8493c;
        }
    }

    /* compiled from: ImageRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m122960d2 = {"coil/compose/AsyncImagePainter$e", "Lq9/a;", "Landroid/graphics/drawable/Drawable;", "placeholder", "", "b", "(Landroid/graphics/drawable/Drawable;)V", "error", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "result", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: coil.compose.AsyncImagePainter$e */
    public static final class C8495e implements InterfaceC62110a {
        public C8495e() {
        }

        @Override // p532q9.InterfaceC62110a
        /* renamed from: b */
        public void mo34551b(Drawable placeholder) {
            AsyncImagePainter.this.m34533Q(new AbstractC8493c.Loading(placeholder != null ? AsyncImagePainter.this.m34530N(placeholder) : null));
        }

        @Override // p532q9.InterfaceC62110a
        /* renamed from: a */
        public void mo34550a(@NotNull Drawable result) {
        }

        @Override // p532q9.InterfaceC62110a
        /* renamed from: c */
        public void mo34552c(Drawable error) {
        }
    }
}
