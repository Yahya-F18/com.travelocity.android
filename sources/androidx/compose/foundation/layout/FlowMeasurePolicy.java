package androidx.compose.foundation.layout;

import androidx.collection.C1763l;
import androidx.compose.foundation.layout.AbstractC2001e0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3337q0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;

/* compiled from: FlowLayout.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u001c\u001a\u00020\u001b*\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010$\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\"J/\u0010%\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\"J/\u0010&\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\"JK\u0010)\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J+\u0010,\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-JK\u0010/\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b/\u0010*J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010DR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010IR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR4\u0010R\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0L¢\u0006\u0002\bM8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR4\u0010T\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0L¢\u0006\u0002\bM8\u0006¢\u0006\f\n\u0004\bF\u0010O\u001a\u0004\bS\u0010QR4\u0010V\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0L¢\u0006\u0002\bM8\u0006¢\u0006\f\n\u0004\b/\u0010O\u001a\u0004\bU\u0010QR4\u0010X\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0L¢\u0006\u0002\bM8\u0006¢\u0006\f\n\u0004\b,\u0010O\u001a\u0004\bW\u0010Q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Y"}, m122960d2 = {"Landroidx/compose/foundation/layout/i0;", "Landroidx/compose/ui/layout/q0;", "Landroidx/compose/foundation/layout/h0;", "", "isHorizontal", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Ll2/h;", "mainAxisSpacing", "Landroidx/compose/foundation/layout/u;", "crossAxisAlignment", "crossAxisArrangementSpacing", "", "maxItemsInMainAxis", "maxLines", "Landroidx/compose/foundation/layout/f0;", HeadingElement.JSON_PROPERTY_OVERFLOW, "<init>", "(ZLandroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/layout/g$m;FLandroidx/compose/foundation/layout/u;FIILandroidx/compose/foundation/layout/f0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", OTUXParamsKeys.OT_UX_HEIGHT, "e", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "d", PhoneLaunchActivity.TAG, "h", "crossAxisAvailable", "crossAxisSpacing", "q", "(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/f0;)I", "arrangementSpacing", "m", "(Ljava/util/List;II)I", "mainAxisAvailable", "l", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "p", "()Z", "b", "Landroidx/compose/foundation/layout/g$e;", "s", "()Landroidx/compose/foundation/layout/g$e;", "Landroidx/compose/foundation/layout/g$m;", "o", "()Landroidx/compose/foundation/layout/g$m;", "F", "Landroidx/compose/foundation/layout/u;", "k", "()Landroidx/compose/foundation/layout/u;", "g", "I", "i", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/Function3;", "Lkotlin/ExtensionFunctionType;", "j", "Lkotlin/jvm/functions/Function3;", "getMaxMainAxisIntrinsicItemSize", "()Lkotlin/jvm/functions/Function3;", "maxMainAxisIntrinsicItemSize", "getMaxCrossAxisIntrinsicItemSize", "maxCrossAxisIntrinsicItemSize", "getMinCrossAxisIntrinsicItemSize", "minCrossAxisIntrinsicItemSize", "getMinMainAxisIntrinsicItemSize", "minMainAxisIntrinsicItemSize", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.i0, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class FlowMeasurePolicy implements InterfaceC3337q0, InterfaceC2013h0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isHorizontal;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final C2008g.e horizontalArrangement;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final C2008g.m verticalArrangement;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float mainAxisSpacing;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2050u crossAxisAlignment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float crossAxisArrangementSpacing;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int maxItemsInMainAxis;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int maxLines;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlowLayoutOverflowState overflow;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function3<InterfaceC3338r, Integer, Integer, Integer> maxMainAxisIntrinsicItemSize;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function3<InterfaceC3338r, Integer, Integer, Integer> maxCrossAxisIntrinsicItemSize;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function3<InterfaceC3338r, Integer, Integer, Integer> minCrossAxisIntrinsicItemSize;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Function3<InterfaceC3338r, Integer, Integer, Integer> minMainAxisIntrinsicItemSize;

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$a */
    public static final class a extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final a f10185d = new a();

        public a() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7482a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14136o0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7482a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$b */
    public static final class b extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final b f10186d = new b();

        public b() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7483a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14134W0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7483a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$c */
    public static final class c extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final c f10187d = new c();

        public c() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7484a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14134W0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7484a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$d */
    public static final class d extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final d f10188d = new d();

        public d() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7485a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14136o0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7485a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$g */
    public static final class g extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final g f10191d = new g();

        public g() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7488a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14132I0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7488a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$h */
    public static final class h extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final h f10192d = new h();

        public h() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7489a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14133R0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7489a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$i */
    public static final class i extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final i f10193d = new i();

        public i() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7490a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14133R0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7490a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", "<anonymous parameter 0>", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$j */
    public static final class j extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final j f10194d = new j();

        public j() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7491a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(interfaceC3338r.mo14132I0(i15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7491a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    public /* synthetic */ FlowMeasurePolicy(boolean z14, C2008g.e eVar, C2008g.m mVar, float f14, AbstractC2050u abstractC2050u, float f15, int i14, int i15, FlowLayoutOverflowState flowLayoutOverflowState, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, eVar, mVar, f14, abstractC2050u, f15, i14, i15, flowLayoutOverflowState);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3337q0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo7474c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends List<? extends InterfaceC3318j0>> list, long j14) {
        if (this.maxLines == 0 || this.maxItemsInMainAxis == 0 || list.isEmpty() || (C42753b.m134726k(j14) == 0 && this.overflow.getType() != AbstractC2001e0.a.Visible)) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, 0, 0, null, e.f10189d, 4, null);
        }
        List list2 = (List) CollectionsKt.m123361v0(list);
        if (list2.isEmpty()) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, 0, 0, null, f.f10190d, 4, null);
        }
        List list3 = (List) CollectionsKt.m123365x0(list, 1);
        InterfaceC3318j0 interfaceC3318j0 = list3 != null ? (InterfaceC3318j0) CollectionsKt.firstOrNull(list3) : null;
        List list4 = (List) CollectionsKt.m123365x0(list, 2);
        InterfaceC3318j0 interfaceC3318j02 = list4 != null ? (InterfaceC3318j0) CollectionsKt.firstOrNull(list4) : null;
        this.overflow.m7403j(list2.size());
        this.overflow.m7405l(this, interfaceC3318j0, interfaceC3318j02, j14);
        return C1997d0.m7322e(interfaceC3327m0, this, list2.iterator(), this.mainAxisSpacing, this.crossAxisArrangementSpacing, C1994c1.m7299c(j14, getIsHorizontal() ? EnumC2057w0.Horizontal : EnumC2057w0.Vertical), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3337q0
    /* renamed from: d */
    public int mo7475d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m123365x0(list, 1);
        InterfaceC3338r interfaceC3338r = list2 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.m123365x0(list, 2);
        flowLayoutOverflowState.m7406m(interfaceC3338r, list3 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), C42754c.m134740b(0, i14, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC3338r> listM123527n = (List) CollectionsKt.firstOrNull(list);
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            return m7479l(listM123527n, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing), interfaceC3340s.mo6757S0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends InterfaceC3338r> listM123527n2 = (List) CollectionsKt.firstOrNull(list);
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        return m7481q(listM123527n2, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing), interfaceC3340s.mo6757S0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3337q0
    /* renamed from: e */
    public int mo7476e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m123365x0(list, 1);
        InterfaceC3338r interfaceC3338r = list2 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.m123365x0(list, 2);
        flowLayoutOverflowState.m7406m(interfaceC3338r, list3 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), C42754c.m134740b(0, 0, 0, i14, 7, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC3338r> listM123527n = (List) CollectionsKt.firstOrNull(list);
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            return m7481q(listM123527n, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing), interfaceC3340s.mo6757S0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends InterfaceC3338r> listM123527n2 = (List) CollectionsKt.firstOrNull(list);
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        return m7479l(listM123527n2, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing), interfaceC3340s.mo6757S0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) other;
        return this.isHorizontal == flowMeasurePolicy.isHorizontal && Intrinsics.m123810e(this.horizontalArrangement, flowMeasurePolicy.horizontalArrangement) && Intrinsics.m123810e(this.verticalArrangement, flowMeasurePolicy.verticalArrangement) && C42759h.m134764r(this.mainAxisSpacing, flowMeasurePolicy.mainAxisSpacing) && Intrinsics.m123810e(this.crossAxisAlignment, flowMeasurePolicy.crossAxisAlignment) && C42759h.m134764r(this.crossAxisArrangementSpacing, flowMeasurePolicy.crossAxisArrangementSpacing) && this.maxItemsInMainAxis == flowMeasurePolicy.maxItemsInMainAxis && this.maxLines == flowMeasurePolicy.maxLines && Intrinsics.m123810e(this.overflow, flowMeasurePolicy.overflow);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3337q0
    /* renamed from: f */
    public int mo7477f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m123365x0(list, 1);
        InterfaceC3338r interfaceC3338r = list2 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.m123365x0(list, 2);
        flowLayoutOverflowState.m7406m(interfaceC3338r, list3 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), C42754c.m134740b(0, i14, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC3338r> listM123527n = (List) CollectionsKt.firstOrNull(list);
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            return m7479l(listM123527n, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing), interfaceC3340s.mo6757S0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends InterfaceC3338r> listM123527n2 = (List) CollectionsKt.firstOrNull(list);
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        return m7480m(listM123527n2, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3337q0
    /* renamed from: h */
    public int mo7478h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m123365x0(list, 1);
        InterfaceC3338r interfaceC3338r = list2 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.m123365x0(list, 2);
        flowLayoutOverflowState.m7406m(interfaceC3338r, list3 != null ? (InterfaceC3338r) CollectionsKt.firstOrNull(list3) : null, getIsHorizontal(), C42754c.m134740b(0, 0, 0, i14, 7, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC3338r> listM123527n = (List) CollectionsKt.firstOrNull(list);
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            return m7480m(listM123527n, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing));
        }
        List<? extends InterfaceC3338r> listM123527n2 = (List) CollectionsKt.firstOrNull(list);
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        return m7479l(listM123527n2, i14, interfaceC3340s.mo6757S0(this.mainAxisSpacing), interfaceC3340s.mo6757S0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.isHorizontal) * 31) + this.horizontalArrangement.hashCode()) * 31) + this.verticalArrangement.hashCode()) * 31) + C42759h.m134765t(this.mainAxisSpacing)) * 31) + this.crossAxisAlignment.hashCode()) * 31) + C42759h.m134765t(this.crossAxisArrangementSpacing)) * 31) + Integer.hashCode(this.maxItemsInMainAxis)) * 31) + Integer.hashCode(this.maxLines)) * 31) + this.overflow.hashCode();
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2013h0
    @NotNull
    /* renamed from: k, reason: from getter */
    public AbstractC2050u getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    /* renamed from: l */
    public final int m7479l(@NotNull List<? extends InterfaceC3338r> measurables, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, @NotNull FlowLayoutOverflowState overflow) {
        return C1763l.m6139e(C1997d0.m7324g(measurables, this.minMainAxisIntrinsicItemSize, this.minCrossAxisIntrinsicItemSize, mainAxisAvailable, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow));
    }

    /* renamed from: m */
    public final int m7480m(@NotNull List<? extends InterfaceC3338r> measurables, int height, int arrangementSpacing) {
        return C1997d0.m7327j(measurables, this.maxMainAxisIntrinsicItemSize, height, arrangementSpacing, this.maxItemsInMainAxis);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2013h0
    @NotNull
    /* renamed from: o, reason: from getter */
    public C2008g.m getVerticalArrangement() {
        return this.verticalArrangement;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2013h0
    /* renamed from: p, reason: from getter */
    public boolean getIsHorizontal() {
        return this.isHorizontal;
    }

    /* renamed from: q */
    public final int m7481q(@NotNull List<? extends InterfaceC3338r> measurables, int crossAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, @NotNull FlowLayoutOverflowState overflow) {
        return C1997d0.m7329l(measurables, this.minMainAxisIntrinsicItemSize, this.minCrossAxisIntrinsicItemSize, crossAxisAvailable, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2013h0
    @NotNull
    /* renamed from: s, reason: from getter */
    public C2008g.e getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    @NotNull
    public String toString() {
        return "FlowMeasurePolicy(isHorizontal=" + this.isHorizontal + ", horizontalArrangement=" + this.horizontalArrangement + ", verticalArrangement=" + this.verticalArrangement + ", mainAxisSpacing=" + ((Object) C42759h.m134766u(this.mainAxisSpacing)) + ", crossAxisAlignment=" + this.crossAxisAlignment + ", crossAxisArrangementSpacing=" + ((Object) C42759h.m134766u(this.crossAxisArrangementSpacing)) + ", maxItemsInMainAxis=" + this.maxItemsInMainAxis + ", maxLines=" + this.maxLines + ", overflow=" + this.overflow + ')';
    }

    public FlowMeasurePolicy(boolean z14, C2008g.e eVar, C2008g.m mVar, float f14, AbstractC2050u abstractC2050u, float f15, int i14, int i15, FlowLayoutOverflowState flowLayoutOverflowState) {
        this.isHorizontal = z14;
        this.horizontalArrangement = eVar;
        this.verticalArrangement = mVar;
        this.mainAxisSpacing = f14;
        this.crossAxisAlignment = abstractC2050u;
        this.crossAxisArrangementSpacing = f15;
        this.maxItemsInMainAxis = i14;
        this.maxLines = i15;
        this.overflow = flowLayoutOverflowState;
        this.maxMainAxisIntrinsicItemSize = getIsHorizontal() ? c.f10187d : d.f10188d;
        this.maxCrossAxisIntrinsicItemSize = getIsHorizontal() ? a.f10185d : b.f10186d;
        this.minCrossAxisIntrinsicItemSize = getIsHorizontal() ? g.f10191d : h.f10192d;
        this.minMainAxisIntrinsicItemSize = getIsHorizontal() ? i.f10193d : j.f10194d;
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$e */
    public static final class e extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final e f10189d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7486a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7486a(@NotNull AbstractC3298c1.a aVar) {
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i0$f */
    public static final class f extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final f f10190d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7487a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7487a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
