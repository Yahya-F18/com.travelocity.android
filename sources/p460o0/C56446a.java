package p460o0;

import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3056i;
import androidx.compose.runtime.SlotWriter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53414b1;
import kotlin.C53417c;
import kotlin.C53419c1;
import kotlin.C53476o1;
import kotlin.InterfaceC53420c2;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53452j;
import kotlin.InterfaceC53462l;
import kotlin.InterfaceC53514y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import p460o0.AbstractC56449d;
import p460o0.C56452g;
import p658v0.IntRef;

/* compiled from: ChangeList.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J)\u0010\u0010\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0003J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0003J\u0015\u0010*\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\u0003J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0003J\r\u0010.\u001a\u00020\b¢\u0006\u0004\b.\u0010\u0003J\u001d\u00101\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J%\u00105\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00100\u001a\u00020/2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0017¢\u0006\u0004\b8\u0010#J)\u0010=\u001a\u00020\b2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\b092\u0006\u0010<\u001a\u00020:¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b@\u0010(J@\u0010F\u001a\u00020\b\"\u0004\b\u0000\u0010A\"\u0004\b\u0001\u0010B2\u0006\u0010\u0013\u001a\u00028\u00012\u001d\u0010E\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0C¢\u0006\u0002\bD¢\u0006\u0004\bF\u0010GJ\u001d\u0010J\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u00172\u0006\u0010I\u001a\u00020\u0017¢\u0006\u0004\bJ\u0010KJ%\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u0017¢\u0006\u0004\bP\u0010#J\u0015\u0010Q\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\bQ\u0010#J\u001d\u0010T\u001a\u00020\b2\u000e\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160R¢\u0006\u0004\bT\u0010UJ\u001b\u0010X\u001a\u00020\b2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\b0V¢\u0006\u0004\bX\u0010YJ\u001d\u0010\\\u001a\u00020\b2\u0006\u0010[\u001a\u00020Z2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\\\u0010]J%\u0010`\u001a\u00020\b2\u000e\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160^2\u0006\u0010_\u001a\u00020Z¢\u0006\u0004\b`\u0010aJ/\u0010g\u001a\u00020\b2\b\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010e\u001a\u00020d2\u0006\u00100\u001a\u00020f2\u0006\u0010L\u001a\u00020f¢\u0006\u0004\bg\u0010hJ%\u0010k\u001a\u00020\b2\u0006\u0010<\u001a\u00020i2\u0006\u0010e\u001a\u00020d2\u0006\u0010j\u001a\u00020f¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\b¢\u0006\u0004\bm\u0010\u0003J!\u0010o\u001a\u00020\b2\u0006\u0010n\u001a\u00020\u00002\n\b\u0002\u0010_\u001a\u0004\u0018\u00010Z¢\u0006\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010r¨\u0006t"}, m122960d2 = {"Lo0/a;", "Lo0/h;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "d", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/e;", "applier", "Landroidx/compose/runtime/j;", "slots", "Ln0/c2;", "rememberManager", "b", "(Ln0/e;Landroidx/compose/runtime/j;Ln0/c2;)V", "Ln0/d2;", "value", "w", "(Ln0/d2;)V", "", "", "groupSlotIndex", "G", "(Ljava/lang/Object;I)V", "Ln0/c;", "anchor", "D", "(Ljava/lang/Object;Ln0/c;I)V", PhoneLaunchActivity.TAG, "(Ln0/c;Ljava/lang/Object;)V", "count", "C", "(I)V", "z", "i", "data", "E", "(Ljava/lang/Object;)V", "p", "o", "(Ln0/c;)V", "m", "B", "x", "Landroidx/compose/runtime/i;", UrlParamsAndKeys.originKey, "r", "(Ln0/c;Landroidx/compose/runtime/i;)V", "Lo0/c;", "fixups", "s", "(Ln0/c;Landroidx/compose/runtime/i;Lo0/c;)V", "offset", "t", "Lkotlin/Function1;", "Ln0/l;", "action", "composition", "l", "(Lkotlin/jvm/functions/Function1;Ln0/l;)V", "node", "I", "T", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "F", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "removeFrom", "moveCount", "y", "(II)V", UrlParamsAndKeys.destinationKey, "u", "(III)V", "distance", "e", "H", "", "nodes", "k", "([Ljava/lang/Object;)V", "Lkotlin/Function0;", "effect", "A", "(Lkotlin/jvm/functions/Function0;)V", "Lv0/d;", "effectiveNodeIndexOut", "j", "(Lv0/d;Ln0/c;)V", "", "effectiveNodeIndex", "g", "(Ljava/util/List;Lv0/d;)V", "Ln0/b1;", "resolvedState", "Landroidx/compose/runtime/c;", "parentContext", "Ln0/c1;", "h", "(Ln0/b1;Landroidx/compose/runtime/c;Ln0/c1;Ln0/c1;)V", "Ln0/y;", "reference", Defaults.ABLY_VERSION_PARAM, "(Ln0/y;Landroidx/compose/runtime/c;Ln0/c1;)V", "n", "changeList", "q", "(Lo0/a;Lv0/d;)V", "Lo0/g;", "Lo0/g;", "operations", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o0.a */
/* loaded from: classes.dex */
public final class C56446a extends AbstractC56453h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C56452g operations = new C56452g();

    /* renamed from: A */
    public final void m175816A(@NotNull Function0<Unit> effect) {
        C56452g c56452g = this.operations;
        AbstractC56449d.a0 a0Var = AbstractC56449d.a0.f223704c;
        c56452g.m175956y(a0Var);
        C56452g.c.m175963d(C56452g.c.m175960a(c56452g), AbstractC56449d.t.m175920a(0), effect);
        if (c56452g.pushedIntMask == c56452g.m175945n(a0Var.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(a0Var.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = a0Var.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(a0Var.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = a0Var.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(a0Var.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + a0Var + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: B */
    public final void m175817B() {
        this.operations.m175955x(AbstractC56449d.b0.f223706c);
    }

    /* renamed from: C */
    public final void m175818C(int count) {
        C56452g c56452g = this.operations;
        AbstractC56449d.c0 c0Var = AbstractC56449d.c0.f223708c;
        c56452g.m175956y(c0Var);
        C56452g.c.m175962c(C56452g.c.m175960a(c56452g), AbstractC56449d.q.m175918a(0), count);
        if (c56452g.pushedIntMask == c56452g.m175945n(c0Var.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(c0Var.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = c0Var.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(c0Var.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = c0Var.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(c0Var.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + c0Var + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: D */
    public final void m175819D(Object value, @NotNull C53417c anchor, int groupSlotIndex) {
        C56452g c56452g = this.operations;
        AbstractC56449d.d0 d0Var = AbstractC56449d.d0.f223710c;
        c56452g.m175956y(d0Var);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), value);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), anchor);
        C56452g.c.m175962c(c56452gM175960a, AbstractC56449d.q.m175918a(0), groupSlotIndex);
        if (c56452g.pushedIntMask == c56452g.m175945n(d0Var.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(d0Var.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = d0Var.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(d0Var.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = d0Var.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(d0Var.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + d0Var + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: E */
    public final void m175820E(Object data) {
        C56452g c56452g = this.operations;
        AbstractC56449d.e0 e0Var = AbstractC56449d.e0.f223712c;
        c56452g.m175956y(e0Var);
        C56452g.c.m175963d(C56452g.c.m175960a(c56452g), AbstractC56449d.t.m175920a(0), data);
        if (c56452g.pushedIntMask == c56452g.m175945n(e0Var.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(e0Var.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = e0Var.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(e0Var.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = e0Var.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(e0Var.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + e0Var + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: F */
    public final <T, V> void m175821F(V value, @NotNull Function2<? super T, ? super V, Unit> block) {
        C56452g c56452g = this.operations;
        AbstractC56449d.f0 f0Var = AbstractC56449d.f0.f223714c;
        c56452g.m175956y(f0Var);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), value);
        int iM175920a = AbstractC56449d.t.m175920a(1);
        Intrinsics.m123813h(block, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        C56452g.c.m175963d(c56452gM175960a, iM175920a, (Function2) TypeIntrinsics.m123877f(block, 2));
        if (c56452g.pushedIntMask == c56452g.m175945n(f0Var.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(f0Var.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = f0Var.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(f0Var.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = f0Var.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(f0Var.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + f0Var + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: G */
    public final void m175822G(Object value, int groupSlotIndex) {
        C56452g c56452g = this.operations;
        AbstractC56449d.g0 g0Var = AbstractC56449d.g0.f223716c;
        c56452g.m175956y(g0Var);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), value);
        C56452g.c.m175962c(c56452gM175960a, AbstractC56449d.q.m175918a(0), groupSlotIndex);
        if (c56452g.pushedIntMask == c56452g.m175945n(g0Var.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(g0Var.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = g0Var.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(g0Var.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = g0Var.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(g0Var.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + g0Var + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: H */
    public final void m175823H(int count) {
        C56452g c56452g = this.operations;
        AbstractC56449d.h0 h0Var = AbstractC56449d.h0.f223718c;
        c56452g.m175956y(h0Var);
        C56452g.c.m175962c(C56452g.c.m175960a(c56452g), AbstractC56449d.q.m175918a(0), count);
        if (c56452g.pushedIntMask == c56452g.m175945n(h0Var.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(h0Var.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = h0Var.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(h0Var.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = h0Var.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(h0Var.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + h0Var + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: I */
    public final void m175824I(Object node) {
        if (node instanceof InterfaceC53452j) {
            this.operations.m175955x(AbstractC56449d.i0.f223720c);
        }
    }

    /* renamed from: a */
    public final void m175825a() {
        this.operations.m175944m();
    }

    /* renamed from: b */
    public final void m175826b(@NotNull InterfaceC53427e<?> applier, @NotNull SlotWriter slots, @NotNull InterfaceC53420c2 rememberManager) {
        this.operations.m175949r(applier, slots, rememberManager);
    }

    /* renamed from: c */
    public final boolean m175827c() {
        return this.operations.m175951t();
    }

    /* renamed from: d */
    public final boolean m175828d() {
        return this.operations.m175952u();
    }

    /* renamed from: e */
    public final void m175829e(int distance) {
        C56452g c56452g = this.operations;
        AbstractC56449d.a aVar = AbstractC56449d.a.f223703c;
        c56452g.m175956y(aVar);
        C56452g.c.m175962c(C56452g.c.m175960a(c56452g), AbstractC56449d.q.m175918a(0), distance);
        if (c56452g.pushedIntMask == c56452g.m175945n(aVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(aVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = aVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(aVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = aVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(aVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + aVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: f */
    public final void m175830f(@NotNull C53417c anchor, Object value) {
        C56452g c56452g = this.operations;
        AbstractC56449d.b bVar = AbstractC56449d.b.f223705c;
        c56452g.m175956y(bVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), anchor);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), value);
        if (c56452g.pushedIntMask == c56452g.m175945n(bVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(bVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = bVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(bVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = bVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(bVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + bVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: g */
    public final void m175831g(@NotNull List<? extends Object> nodes, @NotNull IntRef effectiveNodeIndex) {
        if (nodes.isEmpty()) {
            return;
        }
        C56452g c56452g = this.operations;
        AbstractC56449d.d dVar = AbstractC56449d.d.f223709c;
        c56452g.m175956y(dVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), nodes);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), effectiveNodeIndex);
        if (c56452g.pushedIntMask == c56452g.m175945n(dVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(dVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = dVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(dVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = dVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(dVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + dVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: h */
    public final void m175832h(C53414b1 resolvedState, @NotNull AbstractC3050c parentContext, @NotNull C53419c1 from, @NotNull C53419c1 to4) {
        C56452g c56452g = this.operations;
        AbstractC56449d.e eVar = AbstractC56449d.e.f223711c;
        c56452g.m175956y(eVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), resolvedState);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), parentContext);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(3), to4);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(2), from);
        if (c56452g.pushedIntMask == c56452g.m175945n(eVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(eVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = eVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(eVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = eVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(eVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + eVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: i */
    public final void m175833i() {
        this.operations.m175955x(AbstractC56449d.f.f223713c);
    }

    /* renamed from: j */
    public final void m175834j(@NotNull IntRef effectiveNodeIndexOut, @NotNull C53417c anchor) {
        C56452g c56452g = this.operations;
        AbstractC56449d.g gVar = AbstractC56449d.g.f223715c;
        c56452g.m175956y(gVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), effectiveNodeIndexOut);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), anchor);
        if (c56452g.pushedIntMask == c56452g.m175945n(gVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(gVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = gVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(gVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = gVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(gVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + gVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: k */
    public final void m175835k(@NotNull Object[] nodes) {
        if (nodes.length == 0) {
            return;
        }
        C56452g c56452g = this.operations;
        AbstractC56449d.h hVar = AbstractC56449d.h.f223717c;
        c56452g.m175956y(hVar);
        C56452g.c.m175963d(C56452g.c.m175960a(c56452g), AbstractC56449d.t.m175920a(0), nodes);
        if (c56452g.pushedIntMask == c56452g.m175945n(hVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(hVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = hVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(hVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = hVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(hVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + hVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: l */
    public final void m175836l(@NotNull Function1<? super InterfaceC53462l, Unit> action, @NotNull InterfaceC53462l composition) {
        C56452g c56452g = this.operations;
        AbstractC56449d.i iVar = AbstractC56449d.i.f223719c;
        c56452g.m175956y(iVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), action);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), composition);
        if (c56452g.pushedIntMask == c56452g.m175945n(iVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(iVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = iVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(iVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = iVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(iVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + iVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: m */
    public final void m175837m() {
        this.operations.m175955x(AbstractC56449d.j.f223721c);
    }

    /* renamed from: n */
    public final void m175838n() {
        this.operations.m175955x(AbstractC56449d.k.f223722c);
    }

    /* renamed from: o */
    public final void m175839o(@NotNull C53417c anchor) {
        C56452g c56452g = this.operations;
        AbstractC56449d.l lVar = AbstractC56449d.l.f223723c;
        c56452g.m175956y(lVar);
        C56452g.c.m175963d(C56452g.c.m175960a(c56452g), AbstractC56449d.t.m175920a(0), anchor);
        if (c56452g.pushedIntMask == c56452g.m175945n(lVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(lVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = lVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(lVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = lVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(lVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + lVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: p */
    public final void m175840p() {
        this.operations.m175955x(AbstractC56449d.m.f223724c);
    }

    /* renamed from: q */
    public final void m175841q(@NotNull C56446a changeList, IntRef effectiveNodeIndex) {
        if (changeList.m175828d()) {
            C56452g c56452g = this.operations;
            AbstractC56449d.c cVar = AbstractC56449d.c.f223707c;
            c56452g.m175956y(cVar);
            C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
            C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), changeList);
            C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), effectiveNodeIndex);
            if (c56452g.pushedIntMask == c56452g.m175945n(cVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(cVar.getObjects())) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            int iM175913b = cVar.getInts();
            int i14 = 0;
            for (int i15 = 0; i15 < iM175913b; i15++) {
                if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                    if (i14 > 0) {
                        sb4.append(", ");
                    }
                    sb4.append(cVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                    i14++;
                }
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb5 = new StringBuilder();
            int iM175915d = cVar.getObjects();
            int i16 = 0;
            for (int i17 = 0; i17 < iM175915d; i17++) {
                if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                    if (i14 > 0) {
                        sb5.append(", ");
                    }
                    sb5.append(cVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                    i16++;
                }
            }
            String string2 = sb5.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            C53476o1.m167580b("Error while pushing " + cVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
        }
    }

    /* renamed from: r */
    public final void m175842r(@NotNull C53417c anchor, @NotNull C3056i from) {
        C56452g c56452g = this.operations;
        AbstractC56449d.o oVar = AbstractC56449d.o.f223726c;
        c56452g.m175956y(oVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), anchor);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), from);
        if (c56452g.pushedIntMask == c56452g.m175945n(oVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(oVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = oVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(oVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = oVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(oVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + oVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: s */
    public final void m175843s(@NotNull C53417c anchor, @NotNull C3056i from, @NotNull C56448c fixups) {
        C56452g c56452g = this.operations;
        AbstractC56449d.p pVar = AbstractC56449d.p.f223727c;
        c56452g.m175956y(pVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), anchor);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), from);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(2), fixups);
        if (c56452g.pushedIntMask == c56452g.m175945n(pVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(pVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = pVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(pVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = pVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(pVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + pVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: t */
    public final void m175844t(int offset) {
        C56452g c56452g = this.operations;
        AbstractC56449d.r rVar = AbstractC56449d.r.f223728c;
        c56452g.m175956y(rVar);
        C56452g.c.m175962c(C56452g.c.m175960a(c56452g), AbstractC56449d.q.m175918a(0), offset);
        if (c56452g.pushedIntMask == c56452g.m175945n(rVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(rVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = rVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(rVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = rVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(rVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + rVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: u */
    public final void m175845u(int to4, int from, int count) {
        C56452g c56452g = this.operations;
        AbstractC56449d.s sVar = AbstractC56449d.s.f223729c;
        c56452g.m175956y(sVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175962c(c56452gM175960a, AbstractC56449d.q.m175918a(1), to4);
        C56452g.c.m175962c(c56452gM175960a, AbstractC56449d.q.m175918a(0), from);
        C56452g.c.m175962c(c56452gM175960a, AbstractC56449d.q.m175918a(2), count);
        if (c56452g.pushedIntMask == c56452g.m175945n(sVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(sVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = sVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(sVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = sVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(sVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + sVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: v */
    public final void m175846v(@NotNull InterfaceC53514y composition, @NotNull AbstractC3050c parentContext, @NotNull C53419c1 reference) {
        C56452g c56452g = this.operations;
        AbstractC56449d.v vVar = AbstractC56449d.v.f223731c;
        c56452g.m175956y(vVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(0), composition);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(1), parentContext);
        C56452g.c.m175963d(c56452gM175960a, AbstractC56449d.t.m175920a(2), reference);
        if (c56452g.pushedIntMask == c56452g.m175945n(vVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(vVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = vVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(vVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = vVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(vVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + vVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: w */
    public final void m175847w(@NotNull InterfaceC53425d2 value) {
        C56452g c56452g = this.operations;
        AbstractC56449d.w wVar = AbstractC56449d.w.f223732c;
        c56452g.m175956y(wVar);
        C56452g.c.m175963d(C56452g.c.m175960a(c56452g), AbstractC56449d.t.m175920a(0), value);
        if (c56452g.pushedIntMask == c56452g.m175945n(wVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(wVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = wVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(wVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = wVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(wVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + wVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: x */
    public final void m175848x() {
        this.operations.m175955x(AbstractC56449d.x.f223733c);
    }

    /* renamed from: y */
    public final void m175849y(int removeFrom, int moveCount) {
        C56452g c56452g = this.operations;
        AbstractC56449d.y yVar = AbstractC56449d.y.f223734c;
        c56452g.m175956y(yVar);
        C56452g c56452gM175960a = C56452g.c.m175960a(c56452g);
        C56452g.c.m175962c(c56452gM175960a, AbstractC56449d.q.m175918a(0), removeFrom);
        C56452g.c.m175962c(c56452gM175960a, AbstractC56449d.q.m175918a(1), moveCount);
        if (c56452g.pushedIntMask == c56452g.m175945n(yVar.getInts()) && c56452g.pushedObjectMask == c56452g.m175945n(yVar.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int iM175913b = yVar.getInts();
        int i14 = 0;
        for (int i15 = 0; i15 < iM175913b; i15++) {
            if (((1 << i15) & c56452g.pushedIntMask) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(yVar.mo175916e(AbstractC56449d.q.m175918a(i15)));
                i14++;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int iM175915d = yVar.getObjects();
        int i16 = 0;
        for (int i17 = 0; i17 < iM175915d; i17++) {
            if (((1 << i17) & c56452g.pushedObjectMask) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(yVar.mo175917f(AbstractC56449d.t.m175920a(i17)));
                i16++;
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        C53476o1.m167580b("Error while pushing " + yVar + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
    }

    /* renamed from: z */
    public final void m175850z() {
        this.operations.m175955x(AbstractC56449d.z.f223735c);
    }
}
