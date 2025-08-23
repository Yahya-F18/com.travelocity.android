package p460o0;

import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.C3054g;
import androidx.compose.runtime.C3056i;
import androidx.compose.runtime.SlotWriter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.C53414b1;
import kotlin.C53417c;
import kotlin.C53419c1;
import kotlin.EnumC53475o0;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53514y;
import kotlin.InterfaceC53516y1;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Operation.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/runtime/j;", "slots", "Ln0/e;", "", "applier", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/j;Ln0/e;I)V", "d", "(Landroidx/compose/runtime/j;)I", "Ln0/c;", "anchor", "e", "(Landroidx/compose/runtime/j;Ln0/c;Ln0/e;)I", "Ln0/y;", "composition", "Landroidx/compose/runtime/c;", "parentContext", "Ln0/c1;", "reference", "g", "(Ln0/y;Landroidx/compose/runtime/c;Ln0/c1;Landroidx/compose/runtime/j;)V", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o0.f */
/* loaded from: classes.dex */
public final class C56451f {
    /* renamed from: d */
    public static final int m175927d(SlotWriter slotWriter) {
        int currentGroup = slotWriter.getCurrentGroup();
        int parent = slotWriter.getParent();
        while (parent >= 0 && !slotWriter.m12750t0(parent)) {
            parent = slotWriter.m12675H0(parent);
        }
        int iM12736m0 = parent + 1;
        int iM12671F0 = 0;
        while (iM12736m0 < currentGroup) {
            if (slotWriter.m12740o0(currentGroup, iM12736m0)) {
                if (slotWriter.m12750t0(iM12736m0)) {
                    iM12671F0 = 0;
                }
                iM12736m0++;
            } else {
                iM12671F0 += slotWriter.m12750t0(iM12736m0) ? 1 : slotWriter.m12671F0(iM12736m0);
                iM12736m0 += slotWriter.m12736m0(iM12736m0);
            }
        }
        return iM12671F0;
    }

    /* renamed from: e */
    public static final int m175928e(SlotWriter slotWriter, C53417c c53417c, InterfaceC53427e<Object> interfaceC53427e) {
        int iM12670F = slotWriter.m12670F(c53417c);
        C3049b.m12470Q(slotWriter.getCurrentGroup() < iM12670F);
        m175929f(slotWriter, interfaceC53427e, iM12670F);
        int iM175927d = m175927d(slotWriter);
        while (slotWriter.getCurrentGroup() < iM12670F) {
            if (slotWriter.m12738n0(iM12670F)) {
                if (slotWriter.m12748s0()) {
                    interfaceC53427e.down(slotWriter.m12667D0(slotWriter.getCurrentGroup()));
                    iM175927d = 0;
                }
                slotWriter.m12731j1();
            } else {
                iM175927d += slotWriter.m12709Y0();
            }
        }
        C3049b.m12470Q(slotWriter.getCurrentGroup() == iM12670F);
        return iM175927d;
    }

    /* renamed from: f */
    public static final void m175929f(SlotWriter slotWriter, InterfaceC53427e<Object> interfaceC53427e, int i14) {
        while (!slotWriter.m12742p0(i14)) {
            slotWriter.m12711Z0();
            if (slotWriter.m12750t0(slotWriter.getParent())) {
                interfaceC53427e.mo12153up();
            }
            slotWriter.m12698T();
        }
    }

    /* renamed from: g */
    public static final void m175930g(InterfaceC53514y interfaceC53514y, AbstractC3050c abstractC3050c, C53419c1 c53419c1, SlotWriter slotWriter) {
        C3056i c3056i = new C3056i();
        if (slotWriter.m12714b0()) {
            c3056i.m12625p();
        }
        if (slotWriter.m12712a0()) {
            c3056i.m12624o();
        }
        SlotWriter slotWriterM12614F = c3056i.m12614F();
        try {
            slotWriterM12614F.m12676I();
            slotWriterM12614F.m12733k1(126665345, c53419c1.m167380c());
            SlotWriter.m12658v0(slotWriterM12614F, 0, 1, null);
            slotWriterM12614F.m12743p1(c53419c1.getParameter());
            List<C53417c> listM12665C0 = slotWriter.m12665C0(c53419c1.getAnchor(), 1, slotWriterM12614F);
            slotWriterM12614F.m12709Y0();
            slotWriterM12614F.m12698T();
            slotWriterM12614F.m12700U();
            slotWriterM12614F.m12682L(true);
            C53414b1 c53414b1 = new C53414b1(c3056i);
            C3054g.Companion companion = C3054g.INSTANCE;
            if (companion.m12559b(c3056i, listM12665C0)) {
                a aVar = new a(interfaceC53514y, c53419c1);
                slotWriterM12614F = c3056i.m12614F();
                try {
                    companion.m12558a(slotWriterM12614F, listM12665C0, aVar);
                    Unit unit = Unit.f159932a;
                    slotWriterM12614F.m12682L(true);
                } finally {
                }
            }
            abstractC3050c.mo12302m(c53419c1, c53414b1);
        } finally {
        }
    }

    /* compiled from: Operation.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"o0/f$a", "Ln0/y1;", "Landroidx/compose/runtime/g;", "scope", "", "instance", "Ln0/o0;", "m", "(Landroidx/compose/runtime/g;Ljava/lang/Object;)Ln0/o0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/g;)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o0.f$a */
    public static final class a implements InterfaceC53516y1 {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53514y f223736d;

        /* renamed from: e */
        public final /* synthetic */ C53419c1 f223737e;

        public a(InterfaceC53514y interfaceC53514y, C53419c1 c53419c1) {
            this.f223736d = interfaceC53514y;
            this.f223737e = c53419c1;
        }

        @Override // kotlin.InterfaceC53516y1
        @NotNull
        /* renamed from: m */
        public EnumC53475o0 mo12342m(@NotNull C3054g scope, Object instance) {
            EnumC53475o0 enumC53475o0Mo12342m;
            InterfaceC53514y interfaceC53514y = this.f223736d;
            InterfaceC53516y1 interfaceC53516y1 = interfaceC53514y instanceof InterfaceC53516y1 ? (InterfaceC53516y1) interfaceC53514y : null;
            if (interfaceC53516y1 == null || (enumC53475o0Mo12342m = interfaceC53516y1.mo12342m(scope, instance)) == null) {
                enumC53475o0Mo12342m = EnumC53475o0.IGNORED;
            }
            if (enumC53475o0Mo12342m != EnumC53475o0.IGNORED) {
                return enumC53475o0Mo12342m;
            }
            C53419c1 c53419c1 = this.f223737e;
            c53419c1.m167385h(CollectionsKt.m123320W0(c53419c1.m167381d(), TuplesKt.m122991a(scope, instance)));
            return EnumC53475o0.SCHEDULED;
        }

        @Override // kotlin.InterfaceC53516y1
        /* renamed from: a */
        public void mo12330a(@NotNull Object value) {
        }

        @Override // kotlin.InterfaceC53516y1
        /* renamed from: c */
        public void mo12332c(@NotNull C3054g scope) {
        }
    }
}
