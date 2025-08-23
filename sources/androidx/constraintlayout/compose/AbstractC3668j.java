package androidx.constraintlayout.compose;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p608t2.C71364c;
import p608t2.C71366e;
import p629u2.C74666c;
import p629u2.C74669f;
import p629u2.C74670g;
import p629u2.C74671h;

/* compiled from: ConstraintLayoutBaseScope.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001:\u0003\r\u001a\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u001b\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0014J\u001b\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010 \u001a\u00020\u00192\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010!J+\u0010%\u001a\u00020$2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u00020'2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b(\u0010)R,\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060+0*8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010.R(\u00104\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001a\u00100\u0012\u0004\b3\u0010\u0003\u001a\u0004\b1\u0010\n\"\u0004\b2\u0010\bR\u0014\u00105\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u00100R\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u00067"}, m122960d2 = {"Landroidx/constraintlayout/compose/j;", "", "<init>", "()V", "", "value", "", "n", "(I)V", PhoneLaunchActivity.TAG, "()I", "Landroidx/constraintlayout/compose/n0;", "state", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/n0;)V", "m", "Ll2/h;", "offset", "Landroidx/constraintlayout/compose/j$c;", "e", "(F)Landroidx/constraintlayout/compose/j$c;", "", "fraction", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/constraintlayout/compose/j$b;", "b", "(F)Landroidx/constraintlayout/compose/j$b;", "", "Landroidx/constraintlayout/compose/g;", "elements", SpacingElement.JSON_PROPERTY_MARGIN, "h", "([Landroidx/constraintlayout/compose/g;F)Landroidx/constraintlayout/compose/j$b;", "Landroidx/constraintlayout/compose/e;", "chainStyle", "Landroidx/constraintlayout/compose/g0;", "g", "([Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/e;)Landroidx/constraintlayout/compose/g0;", "Landroidx/constraintlayout/compose/q0;", "j", "([Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/e;)Landroidx/constraintlayout/compose/q0;", "", "Lkotlin/Function1;", "Ljava/util/List;", "l", "()Ljava/util/List;", "tasks", "I", "k", "setHelpersHashCode", "getHelpersHashCode$annotations", "helpersHashCode", "HelpersStartId", "helperId", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.j */
/* loaded from: classes.dex */
public abstract class AbstractC3668j {

    /* renamed from: b, reason: from kotlin metadata */
    public int helpersHashCode;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<C3677n0, Unit>> tasks = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    public final int HelpersStartId = 1000;

    /* renamed from: d, reason: from kotlin metadata */
    public int helperId = 1000;

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/constraintlayout/compose/j$a;", "", "id", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getId$compose_release", "()Ljava/lang/Object;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.j$a, reason: from toString */
    public static final /* data */ class BaselineAnchor {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object id;

        public BaselineAnchor(@NotNull Object id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BaselineAnchor) && Intrinsics.m123810e(this.id, ((BaselineAnchor) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "BaselineAnchor(id=" + this.id + ')';
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Landroidx/constraintlayout/compose/j$b;", "", "id", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/Object;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "I", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.j$b, reason: from toString */
    public static final /* data */ class HorizontalAnchor {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int index;

        public HorizontalAnchor(@NotNull Object id4, int i14) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            this.index = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Object getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HorizontalAnchor)) {
                return false;
            }
            HorizontalAnchor horizontalAnchor = (HorizontalAnchor) other;
            return Intrinsics.m123810e(this.id, horizontalAnchor.id) && this.index == horizontalAnchor.index;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "HorizontalAnchor(id=" + this.id + ", index=" + this.index + ')';
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Landroidx/constraintlayout/compose/j$c;", "", "id", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/Object;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "I", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.j$c, reason: from toString */
    public static final /* data */ class VerticalAnchor {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int index;

        public VerticalAnchor(@NotNull Object id4, int i14) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            this.index = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Object getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerticalAnchor)) {
                return false;
            }
            VerticalAnchor verticalAnchor = (VerticalAnchor) other;
            return Intrinsics.m123810e(this.id, verticalAnchor.id) && this.index == verticalAnchor.index;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "VerticalAnchor(id=" + this.id + ", index=" + this.index + ')';
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.j$d */
    public static final class d extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f20318d;

        /* renamed from: e */
        public final /* synthetic */ float f20319e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14, float f14) {
            super(1);
            this.f20318d = i14;
            this.f20319e = f14;
        }

        /* renamed from: a */
        public final void m15688a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            state.m223241l(Integer.valueOf(this.f20318d)).m234850e(C42759h.m134760k(this.f20319e));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15688a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.j$e */
    public static final class e extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f20320d;

        /* renamed from: e */
        public final /* synthetic */ float f20321e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i14, float f14) {
            super(1);
            this.f20320d = i14;
            this.f20321e = f14;
        }

        /* renamed from: a */
        public final void m15689a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C74669f c74669fM223248t = state.m223248t(Integer.valueOf(this.f20320d));
            float f14 = this.f20321e;
            EnumC42771t enumC42771tM15740w = state.m15740w();
            EnumC42771t enumC42771t = EnumC42771t.Ltr;
            C42759h c42759hM134760k = C42759h.m134760k(f14);
            if (enumC42771tM15740w == enumC42771t) {
                c74669fM223248t.m234850e(c42759hM134760k);
            } else {
                c74669fM223248t.m234853h(c42759hM134760k);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15689a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.j$f */
    public static final class f extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f20322d;

        /* renamed from: e */
        public final /* synthetic */ float f20323e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i14, float f14) {
            super(1);
            this.f20322d = i14;
            this.f20323e = f14;
        }

        /* renamed from: a */
        public final void m15690a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C74669f c74669fM223248t = state.m223248t(Integer.valueOf(this.f20322d));
            float f14 = this.f20323e;
            EnumC42771t enumC42771tM15740w = state.m15740w();
            EnumC42771t enumC42771t = EnumC42771t.Ltr;
            C42759h c42759hM134760k = C42759h.m134760k(f14);
            if (enumC42771tM15740w == enumC42771t) {
                c74669fM223248t.m234853h(c42759hM134760k);
            } else {
                c74669fM223248t.m234850e(c42759hM134760k);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15690a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.j$g */
    public static final class g extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f20324d;

        /* renamed from: e */
        public final /* synthetic */ float f20325e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i14, float f14) {
            super(1);
            this.f20324d = i14;
            this.f20325e = f14;
        }

        /* renamed from: a */
        public final void m15691a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C74669f c74669fM223248t = state.m223248t(Integer.valueOf(this.f20324d));
            float f14 = this.f20325e;
            if (state.m15740w() == EnumC42771t.Ltr) {
                c74669fM223248t.m234851f(f14);
            } else {
                c74669fM223248t.m234851f(1.0f - f14);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15691a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.j$h */
    public static final class h extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f20326d;

        /* renamed from: e */
        public final /* synthetic */ C3662g[] f20327e;

        /* renamed from: f */
        public final /* synthetic */ C3658e f20328f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i14, C3662g[] c3662gArr, C3658e c3658e) {
            super(1);
            this.f20326d = i14;
            this.f20327e = c3662gArr;
            this.f20328f = c3658e;
        }

        /* renamed from: a */
        public final void m15692a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C71364c c71364cM223239j = state.m223239j(Integer.valueOf(this.f20326d), C71366e.e.HORIZONTAL_CHAIN);
            if (c71364cM223239j == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.core.state.helpers.HorizontalChainReference");
            }
            C74670g c74670g = (C74670g) c71364cM223239j;
            C3662g[] c3662gArr = this.f20327e;
            ArrayList arrayList = new ArrayList(c3662gArr.length);
            for (C3662g c3662g : c3662gArr) {
                arrayList.add(c3662g.getId());
            }
            Object[] array = arrayList.toArray(new Object[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            c74670g.m223229q0(Arrays.copyOf(array, array.length));
            c74670g.m234849t0(this.f20328f.getStyle());
            c74670g.apply();
            if (this.f20328f.getBias() != null) {
                state.m223233c(this.f20327e[0].getId()).m223145D(this.f20328f.getBias().floatValue());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15692a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.j$i */
    public static final class i extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f20329d;

        /* renamed from: e */
        public final /* synthetic */ float f20330e;

        /* renamed from: f */
        public final /* synthetic */ C3662g[] f20331f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i14, float f14, C3662g[] c3662gArr) {
            super(1);
            this.f20329d = i14;
            this.f20330e = f14;
            this.f20331f = c3662gArr;
        }

        /* renamed from: a */
        public final void m15693a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C74666c c74666cM223232b = state.m223232b(Integer.valueOf(this.f20329d), C71366e.d.TOP);
            C3662g[] c3662gArr = this.f20331f;
            ArrayList arrayList = new ArrayList(c3662gArr.length);
            for (C3662g c3662g : c3662gArr) {
                arrayList.add(c3662g.getId());
            }
            Object[] array = arrayList.toArray(new Object[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            c74666cM223232b.m223229q0(Arrays.copyOf(array, array.length));
            c74666cM223232b.mo223149H(state.mo15737d(C42759h.m134760k(this.f20330e)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15693a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.j$j */
    public static final class j extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f20332d;

        /* renamed from: e */
        public final /* synthetic */ C3662g[] f20333e;

        /* renamed from: f */
        public final /* synthetic */ C3658e f20334f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i14, C3662g[] c3662gArr, C3658e c3658e) {
            super(1);
            this.f20332d = i14;
            this.f20333e = c3662gArr;
            this.f20334f = c3658e;
        }

        /* renamed from: a */
        public final void m15694a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C71364c c71364cM223239j = state.m223239j(Integer.valueOf(this.f20332d), C71366e.e.VERTICAL_CHAIN);
            if (c71364cM223239j == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.core.state.helpers.VerticalChainReference");
            }
            C74671h c74671h = (C74671h) c71364cM223239j;
            C3662g[] c3662gArr = this.f20333e;
            ArrayList arrayList = new ArrayList(c3662gArr.length);
            for (C3662g c3662g : c3662gArr) {
                arrayList.add(c3662g.getId());
            }
            Object[] array = arrayList.toArray(new Object[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            c74671h.m223229q0(Arrays.copyOf(array, array.length));
            c74671h.m234849t0(this.f20334f.getStyle());
            c74671h.apply();
            if (this.f20334f.getBias() != null) {
                state.m223233c(this.f20333e[0].getId()).m223195n0(this.f20334f.getBias().floatValue());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15694a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static /* synthetic */ HorizontalAnchor m15671i(AbstractC3668j abstractC3668j, C3662g[] c3662gArr, float f14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTopBarrier-3ABfNKs");
        }
        if ((i14 & 2) != 0) {
            f14 = C42759h.m134762p(0);
        }
        return abstractC3668j.m15679h(c3662gArr, f14);
    }

    /* renamed from: a */
    public final void m15672a(@NotNull C3677n0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<T> it = this.tasks.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(state);
        }
    }

    @NotNull
    /* renamed from: b */
    public final HorizontalAnchor m15673b(float offset) {
        int iM15677f = m15677f();
        this.tasks.add(new d(iM15677f, offset));
        m15683n(9);
        m15683n(C42759h.m134765t(offset));
        return new HorizontalAnchor(Integer.valueOf(iM15677f), 0);
    }

    @NotNull
    /* renamed from: c */
    public final VerticalAnchor m15674c(float offset) {
        int iM15677f = m15677f();
        this.tasks.add(new e(iM15677f, offset));
        m15683n(5);
        m15683n(C42759h.m134765t(offset));
        return new VerticalAnchor(Integer.valueOf(iM15677f), 0);
    }

    @NotNull
    /* renamed from: d */
    public final VerticalAnchor m15675d(float fraction) {
        int iM15677f = m15677f();
        this.tasks.add(new g(iM15677f, fraction));
        m15683n(3);
        m15683n(Float.hashCode(fraction));
        return new VerticalAnchor(Integer.valueOf(iM15677f), 0);
    }

    @NotNull
    /* renamed from: e */
    public final VerticalAnchor m15676e(float offset) {
        int iM15677f = m15677f();
        this.tasks.add(new f(iM15677f, offset));
        m15683n(1);
        m15683n(C42759h.m134765t(offset));
        return new VerticalAnchor(Integer.valueOf(iM15677f), 0);
    }

    /* renamed from: f */
    public final int m15677f() {
        int i14 = this.helperId;
        this.helperId = i14 + 1;
        return i14;
    }

    @NotNull
    /* renamed from: g */
    public final C3663g0 m15678g(@NotNull C3662g[] elements, @NotNull C3658e chainStyle) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(chainStyle, "chainStyle");
        int iM15677f = m15677f();
        this.tasks.add(new h(iM15677f, elements, chainStyle));
        m15683n(16);
        for (C3662g c3662g : elements) {
            m15683n(c3662g.hashCode());
        }
        m15683n(chainStyle.hashCode());
        return new C3663g0(Integer.valueOf(iM15677f));
    }

    @NotNull
    /* renamed from: h */
    public final HorizontalAnchor m15679h(@NotNull C3662g[] elements, float margin) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM15677f = m15677f();
        this.tasks.add(new i(iM15677f, margin, elements));
        m15683n(12);
        for (C3662g c3662g : elements) {
            m15683n(c3662g.hashCode());
        }
        m15683n(C42759h.m134765t(margin));
        return new HorizontalAnchor(Integer.valueOf(iM15677f), 0);
    }

    @NotNull
    /* renamed from: j */
    public final C3683q0 m15680j(@NotNull C3662g[] elements, @NotNull C3658e chainStyle) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(chainStyle, "chainStyle");
        int iM15677f = m15677f();
        this.tasks.add(new j(iM15677f, elements, chainStyle));
        m15683n(17);
        for (C3662g c3662g : elements) {
            m15683n(c3662g.hashCode());
        }
        m15683n(chainStyle.hashCode());
        return new C3683q0(Integer.valueOf(iM15677f));
    }

    /* renamed from: k, reason: from getter */
    public final int getHelpersHashCode() {
        return this.helpersHashCode;
    }

    @NotNull
    /* renamed from: l */
    public final List<Function1<C3677n0, Unit>> m15682l() {
        return this.tasks;
    }

    /* renamed from: m */
    public void mo15579m() {
        this.tasks.clear();
        this.helperId = this.HelpersStartId;
        this.helpersHashCode = 0;
    }

    /* renamed from: n */
    public final void m15683n(int value) {
        this.helpersHashCode = ((this.helpersHashCode * 1009) + value) % 1000000007;
    }
}
