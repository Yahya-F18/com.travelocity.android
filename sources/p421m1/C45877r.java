package p421m1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p421m1.C45874p;
import p501p1.C59263f;
import p501p1.C59286m1;
import p501p1.EnumC59280k1;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59283l1;

/* compiled from: PointerIcon.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ*\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u0015R\u001a\u0010&\u001a\u00020!8\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\b\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00109\u001a\u0004\u0018\u0001068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006:"}, m122960d2 = {"Lm1/r;", "Landroidx/compose/ui/Modifier$a;", "Lp1/l1;", "Lp1/c1;", "Lp1/e;", "Lm1/s;", IconElement.JSON_PROPERTY_ICON, "", "overrideDescendants", "<init>", "(Lm1/s;Z)V", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "()V", "onDetach", "S1", "T1", "J1", "I1", "M1", "N1", "()Lm1/r;", "L1", "O1", "K1", "", "d", "Ljava/lang/String;", "R1", "()Ljava/lang/String;", "traverseKey", "value", "e", "Lm1/s;", "getIcon", "()Lm1/s;", "U1", "(Lm1/s;)V", PhoneLaunchActivity.TAG, "Z", "P1", "()Z", "V1", "(Z)V", "g", "cursorInBoundsOfNode", "Lm1/u;", "Q1", "()Lm1/u;", "pointerIconService", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.r */
/* loaded from: classes.dex */
public final class C45877r extends Modifier.AbstractC3066a implements InterfaceC59283l1, InterfaceC59256c1, InterfaceC59260e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String traverseKey = "androidx.compose.ui.input.pointer.PointerHoverIcon";

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC45878s icon;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean overrideDescendants;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean cursorInBoundsOfNode;

    /* compiled from: PointerIcon.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/r;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: m1.r$a */
    public static final class a extends Lambda implements Function1<C45877r, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<C45877r> f184257d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<C45877r> objectRef) {
            super(1);
            this.f184257d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C45877r c45877r) {
            if (this.f184257d.f160328d == null && c45877r.cursorInBoundsOfNode) {
                this.f184257d.f160328d = c45877r;
            } else if (this.f184257d.f160328d != null && c45877r.getOverrideDescendants() && c45877r.cursorInBoundsOfNode) {
                this.f184257d.f160328d = c45877r;
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: PointerIcon.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/r;", "it", "Lp1/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/r;)Lp1/k1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: m1.r$b */
    public static final class b extends Lambda implements Function1<C45877r, EnumC59280k1> {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f184258d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.BooleanRef booleanRef) {
            super(1);
            this.f184258d = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnumC59280k1 invoke(@NotNull C45877r c45877r) {
            if (!c45877r.cursorInBoundsOfNode) {
                return EnumC59280k1.ContinueTraversal;
            }
            this.f184258d.f160321d = false;
            return EnumC59280k1.CancelTraversal;
        }
    }

    /* compiled from: PointerIcon.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/r;", "it", "Lp1/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/r;)Lp1/k1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: m1.r$c */
    public static final class c extends Lambda implements Function1<C45877r, EnumC59280k1> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<C45877r> f184259d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<C45877r> objectRef) {
            super(1);
            this.f184259d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnumC59280k1 invoke(@NotNull C45877r c45877r) {
            EnumC59280k1 enumC59280k1 = EnumC59280k1.ContinueTraversal;
            if (c45877r.cursorInBoundsOfNode) {
                this.f184259d.f160328d = c45877r;
                if (c45877r.getOverrideDescendants()) {
                    return EnumC59280k1.SkipSubtreeAndContinueTraversal;
                }
            }
            return enumC59280k1;
        }
    }

    /* compiled from: PointerIcon.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/r;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: m1.r$d */
    public static final class d extends Lambda implements Function1<C45877r, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<C45877r> f184260d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<C45877r> objectRef) {
            super(1);
            this.f184260d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C45877r c45877r) {
            if (c45877r.getOverrideDescendants() && c45877r.cursorInBoundsOfNode) {
                this.f184260d.f160328d = c45877r;
            }
            return Boolean.TRUE;
        }
    }

    public C45877r(@NotNull InterfaceC45878s interfaceC45878s, boolean z14) {
        this.icon = interfaceC45878s;
        this.overrideDescendants = z14;
    }

    /* renamed from: Q1 */
    private final InterfaceC45880u m144535Q1() {
        return (InterfaceC45880u) C59263f.m185257a(this, C3448c1.m14933n());
    }

    /* renamed from: I1 */
    public final void m144536I1() {
        InterfaceC45880u interfaceC45880uM144535Q1 = m144535Q1();
        if (interfaceC45880uM144535Q1 != null) {
            interfaceC45880uM144535Q1.mo14806a(null);
        }
    }

    /* renamed from: J1 */
    public final void m144537J1() {
        InterfaceC45878s interfaceC45878s;
        C45877r c45877rM144542O1 = m144542O1();
        if (c45877rM144542O1 == null || (interfaceC45878s = c45877rM144542O1.icon) == null) {
            interfaceC45878s = this.icon;
        }
        InterfaceC45880u interfaceC45880uM144535Q1 = m144535Q1();
        if (interfaceC45880uM144535Q1 != null) {
            interfaceC45880uM144535Q1.mo14806a(interfaceC45878s);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K1 */
    public final void m144538K1() {
        Unit unit;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C59286m1.m185369d(this, new a(objectRef));
        C45877r c45877r = (C45877r) objectRef.f160328d;
        if (c45877r != null) {
            c45877r.m144537J1();
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m144536I1();
        }
    }

    /* renamed from: L1 */
    public final void m144539L1() {
        C45877r c45877rM144541N1;
        if (this.cursorInBoundsOfNode) {
            if (!this.overrideDescendants && (c45877rM144541N1 = m144541N1()) != null) {
                this = c45877rM144541N1;
            }
            this.m144537J1();
        }
    }

    /* renamed from: M1 */
    public final void m144540M1() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f160321d = true;
        if (!this.overrideDescendants) {
            C59286m1.m185371f(this, new b(booleanRef));
        }
        if (booleanRef.f160321d) {
            m144537J1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N1 */
    public final C45877r m144541N1() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C59286m1.m185371f(this, new c(objectRef));
        return (C45877r) objectRef.f160328d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O1 */
    public final C45877r m144542O1() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C59286m1.m185369d(this, new d(objectRef));
        return (C45877r) objectRef.f160328d;
    }

    /* renamed from: P1, reason: from getter */
    public final boolean getOverrideDescendants() {
        return this.overrideDescendants;
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        if (pass == EnumC45872o.Main) {
            int type = pointerEvent.getType();
            C45874p.Companion companion = C45874p.INSTANCE;
            if (C45874p.m144509i(type, companion.m144510a())) {
                m144545S1();
            } else if (C45874p.m144509i(pointerEvent.getType(), companion.m144511b())) {
                m144546T1();
            }
        }
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: R1, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }

    /* renamed from: S1 */
    public final void m144545S1() {
        this.cursorInBoundsOfNode = true;
        m144540M1();
    }

    /* renamed from: T1 */
    public final void m144546T1() {
        if (this.cursorInBoundsOfNode) {
            this.cursorInBoundsOfNode = false;
            if (getIsAttached()) {
                m144538K1();
            }
        }
    }

    /* renamed from: U1 */
    public final void m144547U1(@NotNull InterfaceC45878s interfaceC45878s) {
        if (Intrinsics.m123810e(this.icon, interfaceC45878s)) {
            return;
        }
        this.icon = interfaceC45878s;
        if (this.cursorInBoundsOfNode) {
            m144540M1();
        }
    }

    /* renamed from: V1 */
    public final void m144548V1(boolean z14) {
        if (this.overrideDescendants != z14) {
            this.overrideDescendants = z14;
            if (z14) {
                if (this.cursorInBoundsOfNode) {
                    m144537J1();
                }
            } else if (this.cursorInBoundsOfNode) {
                m144539L1();
            }
        }
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        m144546T1();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        m144546T1();
        super.onDetach();
    }
}
