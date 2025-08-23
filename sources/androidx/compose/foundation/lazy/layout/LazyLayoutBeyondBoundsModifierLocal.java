package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.lazy.layout.C2165i;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3317j;
import androidx.compose.p019ui.layout.InterfaceC3314i;
import androidx.compose.p019ui.modifier.C3365j;
import androidx.compose.p019ui.modifier.ModifierLocalProvider;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 22\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0002:\u00013B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0012\u001a\u00020\u0007*\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001b\u001a\u00020\u0007*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001d\u001a\u00020\u0007*\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0011J=\u0010%\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u0015\u001a\u00020\u000f2\u0019\u0010\"\u001a\u0015\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f¢\u0006\u0002\b!H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00101\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/layout/i;", "Landroidx/compose/foundation/lazy/layout/k;", "state", "Landroidx/compose/foundation/lazy/layout/i;", "beyondBoundsInfo", "", "reverseLayout", "Ll2/t;", "layoutDirection", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "<init>", "(Landroidx/compose/foundation/lazy/layout/k;Landroidx/compose/foundation/lazy/layout/i;ZLl2/t;Landroidx/compose/foundation/gestures/c0;)V", "Landroidx/compose/ui/layout/i$b;", "isForward-4vf7U8o", "(I)Z", "isForward", "Landroidx/compose/foundation/lazy/layout/i$a;", "currentInterval", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "addNextInterval-FR3nfPY", "(Landroidx/compose/foundation/lazy/layout/i$a;I)Landroidx/compose/foundation/lazy/layout/i$a;", "addNextInterval", "hasMoreContent-FR3nfPY", "(Landroidx/compose/foundation/lazy/layout/i$a;I)Z", "hasMoreContent", "isOppositeToOrientation-4vf7U8o", "isOppositeToOrientation", "T", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/i$a;", "Lkotlin/ExtensionFunctionType;", "block", "layout-o7g1Pn8", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "layout", "Landroidx/compose/foundation/lazy/layout/k;", "Landroidx/compose/foundation/lazy/layout/i;", "Z", "Ll2/t;", "Landroidx/compose/foundation/gestures/c0;", "Landroidx/compose/ui/modifier/j;", "getKey", "()Landroidx/compose/ui/modifier/j;", Element.JSON_PROPERTY_KEY, "getValue", "()Landroidx/compose/ui/layout/i;", "value", "Companion", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class LazyLayoutBeyondBoundsModifierLocal implements ModifierLocalProvider<InterfaceC3314i>, InterfaceC3314i {
    public static final int $stable = 0;

    @NotNull
    private static final C2139a emptyBeyondBoundsScope = new C2139a();

    @NotNull
    private final C2165i beyondBoundsInfo;

    @NotNull
    private final EnumC42771t layoutDirection;

    @NotNull
    private final EnumC1906c0 orientation;
    private final boolean reverseLayout;

    @NotNull
    private final InterfaceC2169k state;

    /* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$a", "Landroidx/compose/ui/layout/i$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "hasMoreContent", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$a */
    public static final class C2139a implements InterfaceC3314i.a {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean hasMoreContent;

        @Override // androidx.compose.p019ui.layout.InterfaceC3314i.a
        /* renamed from: a, reason: from getter */
        public boolean getHasMoreContent() {
            return this.hasMoreContent;
        }
    }

    /* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$c */
    public /* synthetic */ class C2141c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10721a;

        static {
            int[] iArr = new int[EnumC42771t.values().length];
            try {
                iArr[EnumC42771t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42771t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10721a = iArr;
        }
    }

    /* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"androidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$d", "Landroidx/compose/ui/layout/i$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "hasMoreContent", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$d */
    public static final class C2142d implements InterfaceC3314i.a {

        /* renamed from: b */
        public final /* synthetic */ Ref.ObjectRef<C2165i.Interval> f10723b;

        /* renamed from: c */
        public final /* synthetic */ int f10724c;

        public C2142d(Ref.ObjectRef<C2165i.Interval> objectRef, int i14) {
            this.f10723b = objectRef;
            this.f10724c = i14;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3314i.a
        /* renamed from: a */
        public boolean getHasMoreContent() {
            return LazyLayoutBeyondBoundsModifierLocal.this.m279738hasMoreContentFR3nfPY(this.f10723b.f160328d, this.f10724c);
        }
    }

    public LazyLayoutBeyondBoundsModifierLocal(@NotNull InterfaceC2169k interfaceC2169k, @NotNull C2165i c2165i, boolean z14, @NotNull EnumC42771t enumC42771t, @NotNull EnumC1906c0 enumC1906c0) {
        this.state = interfaceC2169k;
        this.beyondBoundsInfo = c2165i;
        this.reverseLayout = z14;
        this.layoutDirection = enumC42771t;
        this.orientation = enumC1906c0;
    }

    /* renamed from: addNextInterval-FR3nfPY, reason: not valid java name */
    private final C2165i.Interval m279737addNextIntervalFR3nfPY(C2165i.Interval currentInterval, int direction) {
        int start = currentInterval.getStart();
        int end = currentInterval.getEnd();
        if (m279739isForward4vf7U8o(direction)) {
            end++;
        } else {
            start--;
        }
        return this.beyondBoundsInfo.m8072a(start, end);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hasMoreContent-FR3nfPY, reason: not valid java name */
    public final boolean m279738hasMoreContentFR3nfPY(C2165i.Interval interval, int i14) {
        if (m279740isOppositeToOrientation4vf7U8o(i14)) {
            return false;
        }
        return m279739isForward4vf7U8o(i14) ? interval.getEnd() < this.state.getItemCount() - 1 : interval.getStart() > 0;
    }

    /* renamed from: isForward-4vf7U8o, reason: not valid java name */
    private final boolean m279739isForward4vf7U8o(int i14) {
        InterfaceC3314i.b.Companion companion = InterfaceC3314i.b.INSTANCE;
        if (InterfaceC3314i.b.m14076h(i14, companion.m14079c())) {
            return false;
        }
        if (InterfaceC3314i.b.m14076h(i14, companion.m14078b())) {
            return true;
        }
        if (InterfaceC3314i.b.m14076h(i14, companion.m14077a())) {
            return this.reverseLayout;
        }
        if (InterfaceC3314i.b.m14076h(i14, companion.m14080d())) {
            return !this.reverseLayout;
        }
        if (InterfaceC3314i.b.m14076h(i14, companion.m14081e())) {
            int i15 = C2141c.f10721a[this.layoutDirection.ordinal()];
            if (i15 == 1) {
                return this.reverseLayout;
            }
            if (i15 == 2) {
                return !this.reverseLayout;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!InterfaceC3314i.b.m14076h(i14, companion.m14082f())) {
            C2167j.m8084c();
            throw new KotlinNothingValueException();
        }
        int i16 = C2141c.f10721a[this.layoutDirection.ordinal()];
        if (i16 == 1) {
            return !this.reverseLayout;
        }
        if (i16 == 2) {
            return this.reverseLayout;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: isOppositeToOrientation-4vf7U8o, reason: not valid java name */
    private final boolean m279740isOppositeToOrientation4vf7U8o(int i14) {
        InterfaceC3314i.b.Companion companion = InterfaceC3314i.b.INSTANCE;
        if (InterfaceC3314i.b.m14076h(i14, companion.m14077a()) ? true : InterfaceC3314i.b.m14076h(i14, companion.m14080d())) {
            return this.orientation == EnumC1906c0.Horizontal;
        }
        if (InterfaceC3314i.b.m14076h(i14, companion.m14081e()) ? true : InterfaceC3314i.b.m14076h(i14, companion.m14082f())) {
            return this.orientation == EnumC1906c0.Vertical;
        }
        if (InterfaceC3314i.b.m14076h(i14, companion.m14079c()) ? true : InterfaceC3314i.b.m14076h(i14, companion.m14078b())) {
            return false;
        }
        C2167j.m8084c();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    @NotNull
    public C3365j<InterfaceC3314i> getKey() {
        return C3317j.m14087a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    @NotNull
    public InterfaceC3314i getValue() {
        return this;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3314i
    /* renamed from: layout-o7g1Pn8, reason: not valid java name */
    public <T> T mo279741layouto7g1Pn8(int direction, @NotNull Function1<? super InterfaceC3314i.a, ? extends T> block) {
        if (this.state.getItemCount() <= 0 || !this.state.mo7847c()) {
            return block.invoke(emptyBeyondBoundsScope);
        }
        int iMo7848d = m279739isForward4vf7U8o(direction) ? this.state.mo7848d() : this.state.mo7846b();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = (T) this.beyondBoundsInfo.m8072a(iMo7848d, iMo7848d);
        T tInvoke = null;
        while (tInvoke == null && m279738hasMoreContentFR3nfPY((C2165i.Interval) objectRef.f160328d, direction)) {
            T t14 = (T) m279737addNextIntervalFR3nfPY((C2165i.Interval) objectRef.f160328d, direction);
            this.beyondBoundsInfo.m8076e((C2165i.Interval) objectRef.f160328d);
            objectRef.f160328d = t14;
            this.state.mo7845a();
            tInvoke = block.invoke(new C2142d(objectRef, direction));
        }
        this.beyondBoundsInfo.m8076e((C2165i.Interval) objectRef.f160328d);
        this.state.mo7845a();
        return tInvoke;
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}
