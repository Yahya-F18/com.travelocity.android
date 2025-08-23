package p501p1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.ModifierInfo;
import androidx.compose.p019ui.node.AbstractC3386l;
import androidx.compose.p019ui.node.C3375a;
import androidx.compose.p019ui.node.C3378d;
import androidx.compose.p019ui.node.C3379e;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.node.ModifierNodeElement;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;

/* compiled from: NodeChain.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u0001:\u0002GKB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00060\u0018R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u000bJ\u001f\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0000¢\u0006\u0004\b4\u0010\u000eJ\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u000eJ\r\u00107\u001a\u00020\f¢\u0006\u0004\b7\u0010\u000eJ\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020908¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\fH\u0000¢\u0006\u0004\b<\u0010\u000eJ\u000f\u0010=\u001a\u00020\fH\u0000¢\u0006\u0004\b=\u0010\u000eJ\u001e\u0010@\u001a\u00020\u00162\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>H\u0000ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0010H\u0000¢\u0006\u0004\bC\u0010AJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b1\u0010IR\u001a\u0010O\u001a\u00020J8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010U\u001a\u00020\u001c2\u0006\u0010P\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010 \u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010\bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bY\u0010W\u001a\u0004\bZ\u0010\bR\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\\R\u001c\u0010`\u001a\b\u0018\u00010\u0018R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010_R\u0014\u0010c\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006d"}, m122960d2 = {"Lp1/m0;", "", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/Modifier$a;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/compose/ui/Modifier$a;", "paddedHead", "E", "(Landroidx/compose/ui/Modifier$a;)Landroidx/compose/ui/Modifier$a;", "", "C", "()V", "head", "", "offset", "Lp0/b;", "Landroidx/compose/ui/Modifier$Element;", "before", "after", "", "shouldAttachOnInsert", "Lp1/m0$a;", "j", "(Landroidx/compose/ui/Modifier$a;ILp0/b;Lp0/b;Z)Lp1/m0$a;", "start", "Landroidx/compose/ui/node/l;", "coordinator", "w", "(Landroidx/compose/ui/Modifier$a;Landroidx/compose/ui/node/l;)V", "tail", "B", "(ILp0/b;Lp0/b;Landroidx/compose/ui/Modifier$a;Z)V", "node", "h", "x", ModuleResponse.JSON_PROPERTY_ELEMENT, LocalState.JSON_PROPERTY_PARENT, "g", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$a;)Landroidx/compose/ui/Modifier$a;", "s", "(Landroidx/compose/ui/Modifier$a;Landroidx/compose/ui/Modifier$a;)Landroidx/compose/ui/Modifier$a;", "prev", "next", "G", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$a;)V", "Landroidx/compose/ui/Modifier;", "m", "F", "(Landroidx/compose/ui/Modifier;)V", "y", "D", "t", "z", "", "Landroidx/compose/ui/layout/p0;", "n", "()Ljava/util/List;", "u", "A", "Lp1/p0;", "type", "r", "(I)Z", "mask", "q", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/d;", "b", "Landroidx/compose/ui/node/d;", "l", "()Landroidx/compose/ui/node/d;", "innerCoordinator", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/node/l;", "o", "()Landroidx/compose/ui/node/l;", "outerCoordinator", "d", "Landroidx/compose/ui/Modifier$a;", "p", "e", "k", PhoneLaunchActivity.TAG, "Lp0/b;", "current", "buffer", "Lp1/m0$a;", "cachedDiffer", "i", "()I", "aggregateChildKindSet", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.m0 */
/* loaded from: classes.dex */
public final class C59285m0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode layoutNode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C3378d innerCoordinator;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public AbstractC3386l outerCoordinator;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Modifier.AbstractC3066a tail;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Modifier.AbstractC3066a head;

    /* renamed from: f, reason: from kotlin metadata */
    public C59138b<Modifier.Element> current;

    /* renamed from: g, reason: from kotlin metadata */
    public C59138b<Modifier.Element> buffer;

    /* renamed from: h, reason: from kotlin metadata */
    public a cachedDiffer;

    /* compiled from: NodeChain.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0082\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0014R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b'\u0010&R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lp1/m0$a;", "Lp1/m;", "Landroidx/compose/ui/Modifier$a;", "node", "", "offset", "Lp0/b;", "Landroidx/compose/ui/Modifier$Element;", "before", "after", "", "shouldAttachOnInsert", "<init>", "(Lp1/m0;Landroidx/compose/ui/Modifier$a;ILp0/b;Lp0/b;Z)V", "oldIndex", "newIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Z", "", "b", "(I)V", "atIndex", "remove", "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/Modifier$a;", "getNode", "()Landroidx/compose/ui/Modifier$a;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier$a;)V", "I", "getOffset", "()I", "g", "Lp0/b;", "getBefore", "()Lp0/b;", "e", "(Lp0/b;)V", "d", "getAfter", "Z", "getShouldAttachOnInsert", "()Z", "h", "(Z)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: p1.m0$a */
    public final class a implements InterfaceC59284m {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Modifier.AbstractC3066a node;

        /* renamed from: b, reason: from kotlin metadata */
        public int offset;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public C59138b<Modifier.Element> before;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public C59138b<Modifier.Element> after;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean shouldAttachOnInsert;

        public a(@NotNull Modifier.AbstractC3066a abstractC3066a, int i14, @NotNull C59138b<Modifier.Element> c59138b, @NotNull C59138b<Modifier.Element> c59138b2, boolean z14) {
            this.node = abstractC3066a;
            this.offset = i14;
            this.before = c59138b;
            this.after = c59138b2;
            this.shouldAttachOnInsert = z14;
        }

        @Override // p501p1.InterfaceC59284m
        /* renamed from: a */
        public boolean mo185325a(int oldIndex, int newIndex) {
            return C59288n0.m185379d(this.before.m185078p()[this.offset + oldIndex], this.after.m185078p()[this.offset + newIndex]) != 0;
        }

        @Override // p501p1.InterfaceC59284m
        /* renamed from: b */
        public void mo185326b(int newIndex) {
            int i14 = this.offset + newIndex;
            this.node = C59285m0.this.m185341g(this.after.m185078p()[i14], this.node);
            C59285m0.m185331d(C59285m0.this);
            if (!this.shouldAttachOnInsert) {
                this.node.setInsertedNodeAwaitingAttachForInvalidation$ui_release(true);
                return;
            }
            Modifier.AbstractC3066a child = this.node.getChild();
            Intrinsics.m123812g(child);
            AbstractC3386l coordinator = child.getCoordinator();
            Intrinsics.m123812g(coordinator);
            InterfaceC59308x interfaceC59308xM185262d = C59269h.m185262d(this.node);
            if (interfaceC59308xM185262d != null) {
                C3379e c3379e = new C3379e(C59285m0.this.getLayoutNode(), interfaceC59308xM185262d);
                this.node.updateCoordinator$ui_release(c3379e);
                C59285m0.this.m185357w(this.node, c3379e);
                c3379e.m14670r3(coordinator.getWrappedBy());
                c3379e.m14668q3(coordinator);
                coordinator.m14670r3(c3379e);
            } else {
                this.node.updateCoordinator$ui_release(coordinator);
            }
            this.node.markAsAttached$ui_release();
            this.node.runAttachLifecycle$ui_release();
            C59295q0.m185388a(this.node);
        }

        @Override // p501p1.InterfaceC59284m
        /* renamed from: c */
        public void mo185327c(int oldIndex, int newIndex) {
            Modifier.AbstractC3066a child = this.node.getChild();
            Intrinsics.m123812g(child);
            this.node = child;
            C59138b<Modifier.Element> c59138b = this.before;
            Modifier.Element element = c59138b.m185078p()[this.offset + oldIndex];
            C59138b<Modifier.Element> c59138b2 = this.after;
            Modifier.Element element2 = c59138b2.m185078p()[this.offset + newIndex];
            if (Intrinsics.m123810e(element, element2)) {
                C59285m0.m185331d(C59285m0.this);
            } else {
                C59285m0.this.m185340G(element, element2, this.node);
                C59285m0.m185331d(C59285m0.this);
            }
        }

        /* renamed from: d */
        public final void m185361d(@NotNull C59138b<Modifier.Element> c59138b) {
            this.after = c59138b;
        }

        /* renamed from: e */
        public final void m185362e(@NotNull C59138b<Modifier.Element> c59138b) {
            this.before = c59138b;
        }

        /* renamed from: f */
        public final void m185363f(@NotNull Modifier.AbstractC3066a abstractC3066a) {
            this.node = abstractC3066a;
        }

        /* renamed from: g */
        public final void m185364g(int i14) {
            this.offset = i14;
        }

        /* renamed from: h */
        public final void m185365h(boolean z14) {
            this.shouldAttachOnInsert = z14;
        }

        @Override // p501p1.InterfaceC59284m
        public void remove(int atIndex, int oldIndex) {
            Modifier.AbstractC3066a child = this.node.getChild();
            Intrinsics.m123812g(child);
            C59285m0.m185331d(C59285m0.this);
            if ((C59293p0.m185387a(2) & child.getKindSet()) != 0) {
                AbstractC3386l coordinator = child.getCoordinator();
                Intrinsics.m123812g(coordinator);
                AbstractC3386l abstractC3386lM14639M2 = coordinator.getWrappedBy();
                AbstractC3386l abstractC3386lM14638L2 = coordinator.getWrapped();
                Intrinsics.m123812g(abstractC3386lM14638L2);
                if (abstractC3386lM14639M2 != null) {
                    abstractC3386lM14639M2.m14668q3(abstractC3386lM14638L2);
                }
                abstractC3386lM14638L2.m14670r3(abstractC3386lM14639M2);
                C59285m0.this.m185357w(this.node, abstractC3386lM14638L2);
            }
            this.node = C59285m0.this.m185342h(child);
        }
    }

    /* compiled from: NodeChain.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, m122960d2 = {"Lp1/m0$b;", "", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.m0$b */
    public interface b {
    }

    public C59285m0(@NotNull LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
        C3378d c3378d = new C3378d(layoutNode);
        this.innerCoordinator = c3378d;
        this.outerCoordinator = c3378d;
        C59277j1 c59277j1M14374F3 = c3378d.mo14379K2();
        this.tail = c59277j1M14374F3;
        this.head = c59277j1M14374F3;
    }

    /* renamed from: d */
    public static final /* synthetic */ b m185331d(C59285m0 c59285m0) {
        c59285m0.getClass();
        return null;
    }

    /* renamed from: A */
    public final void m185334A() {
        for (Modifier.AbstractC3066a tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.runDetachLifecycle$ui_release();
            }
        }
    }

    /* renamed from: B */
    public final void m185335B(int offset, C59138b<Modifier.Element> before, C59138b<Modifier.Element> after, Modifier.AbstractC3066a tail, boolean shouldAttachOnInsert) {
        C59279k0.m185307e(before.getSize() - offset, after.getSize() - offset, m185344j(tail, offset, before, after, shouldAttachOnInsert));
        m185336C();
    }

    /* renamed from: C */
    public final void m185336C() {
        int kindSet = 0;
        for (Modifier.AbstractC3066a parent = this.tail.getParent(); parent != null && parent != C59288n0.f235582a; parent = parent.getParent()) {
            kindSet |= parent.getKindSet();
            parent.setAggregateChildKindSet$ui_release(kindSet);
        }
    }

    /* renamed from: D */
    public final void m185337D() {
        AbstractC3386l c3379e;
        AbstractC3386l abstractC3386l = this.innerCoordinator;
        for (Modifier.AbstractC3066a parent = this.tail.getParent(); parent != null; parent = parent.getParent()) {
            InterfaceC59308x interfaceC59308xM185262d = C59269h.m185262d(parent);
            if (interfaceC59308xM185262d != null) {
                if (parent.getCoordinator() != null) {
                    AbstractC3386l coordinator = parent.getCoordinator();
                    Intrinsics.m123813h(coordinator, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    c3379e = (C3379e) coordinator;
                    InterfaceC59308x interfaceC59308xM14386G3 = c3379e.getLayoutModifierNode();
                    c3379e.m14389K3(interfaceC59308xM185262d);
                    if (interfaceC59308xM14386G3 != parent) {
                        c3379e.m14652a3();
                    }
                } else {
                    c3379e = new C3379e(this.layoutNode, interfaceC59308xM185262d);
                    parent.updateCoordinator$ui_release(c3379e);
                }
                abstractC3386l.m14670r3(c3379e);
                c3379e.m14668q3(abstractC3386l);
                abstractC3386l = c3379e;
            } else {
                parent.updateCoordinator$ui_release(abstractC3386l);
            }
        }
        LayoutNode layoutNodeM14301q0 = this.layoutNode.m14301q0();
        abstractC3386l.m14670r3(layoutNodeM14301q0 != null ? layoutNodeM14301q0.m14243Q() : null);
        this.outerCoordinator = abstractC3386l;
    }

    /* renamed from: E */
    public final Modifier.AbstractC3066a m185338E(Modifier.AbstractC3066a paddedHead) {
        if (!(paddedHead == C59288n0.f235582a)) {
            C56809a.m177183b("trimChain called on already trimmed chain");
        }
        Modifier.AbstractC3066a child = C59288n0.f235582a.getChild();
        if (child == null) {
            child = this.tail;
        }
        child.setParent$ui_release(null);
        C59288n0.f235582a.setChild$ui_release(null);
        C59288n0.f235582a.setAggregateChildKindSet$ui_release(-1);
        C59288n0.f235582a.updateCoordinator$ui_release(null);
        if (!(child != C59288n0.f235582a)) {
            C56809a.m177183b("trimChain did not update the head");
        }
        return child;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r6 >= r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r7 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r9 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        r5 = r13;
        r5.m185335B(r6, r7, r8, r9, !r13.layoutNode.m14204B());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        p461o1.C56809a.m177184c("structuralUpdate requires a non-null tail");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        p461o1.C56809a.m177184c("expected prior modifier list to be non-empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        r5 = r13;
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m185339F(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r14) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p501p1.C59285m0.m185339F(androidx.compose.ui.Modifier):void");
    }

    /* renamed from: G */
    public final void m185340G(Modifier.Element prev, Modifier.Element next, Modifier.AbstractC3066a node) {
        if ((prev instanceof ModifierNodeElement) && (next instanceof ModifierNodeElement)) {
            C59288n0.m185381f((ModifierNodeElement) next, node);
            if (node.getIsAttached()) {
                C59295q0.m185392e(node);
                return;
            } else {
                node.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(true);
                return;
            }
        }
        if (!(node instanceof C3375a)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        ((C3375a) node).m14345M1(next);
        if (node.getIsAttached()) {
            C59295q0.m185392e(node);
        } else {
            node.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(true);
        }
    }

    /* renamed from: g */
    public final Modifier.AbstractC3066a m185341g(Modifier.Element element, Modifier.AbstractC3066a parent) {
        Modifier.AbstractC3066a c3375a;
        if (element instanceof ModifierNodeElement) {
            c3375a = ((ModifierNodeElement) element).getNode();
            c3375a.setKindSet$ui_release(C59295q0.m185395h(c3375a));
        } else {
            c3375a = new C3375a(element);
        }
        if (c3375a.getIsAttached()) {
            C56809a.m177183b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        c3375a.setInsertedNodeAwaitingAttachForInvalidation$ui_release(true);
        return m185353s(c3375a, parent);
    }

    /* renamed from: h */
    public final Modifier.AbstractC3066a m185342h(Modifier.AbstractC3066a node) {
        if (node.getIsAttached()) {
            C59295q0.m185391d(node);
            node.runDetachLifecycle$ui_release();
            node.markAsDetached$ui_release();
        }
        return m185358x(node);
    }

    /* renamed from: i */
    public final int m185343i() {
        return this.head.getAggregateChildKindSet();
    }

    /* renamed from: j */
    public final a m185344j(Modifier.AbstractC3066a head, int offset, C59138b<Modifier.Element> before, C59138b<Modifier.Element> after, boolean shouldAttachOnInsert) {
        a aVar = this.cachedDiffer;
        if (aVar == null) {
            a aVar2 = new a(head, offset, before, after, shouldAttachOnInsert);
            this.cachedDiffer = aVar2;
            return aVar2;
        }
        aVar.m185363f(head);
        aVar.m185364g(offset);
        aVar.m185362e(before);
        aVar.m185361d(after);
        aVar.m185365h(shouldAttachOnInsert);
        return aVar;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final Modifier.AbstractC3066a getHead() {
        return this.head;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final C3378d getInnerCoordinator() {
        return this.innerCoordinator;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    @NotNull
    /* renamed from: n */
    public final List<ModifierInfo> m185348n() {
        C59138b<Modifier.Element> c59138b = this.current;
        if (c59138b == null) {
            return C41063f.m123527n();
        }
        int i14 = 0;
        C59138b c59138b2 = new C59138b(new ModifierInfo[c59138b.getSize()], 0);
        Modifier.AbstractC3066a head = getHead();
        while (head != null && head != getTail()) {
            AbstractC3386l coordinator = head.getCoordinator();
            if (coordinator == null) {
                throw new IllegalArgumentException("getModifierInfo called on node with no coordinator");
            }
            InterfaceC59307w0 interfaceC59307w0M14635F2 = coordinator.getLayer();
            InterfaceC59307w0 interfaceC59307w0M14635F22 = this.innerCoordinator.getLayer();
            Modifier.AbstractC3066a child = head.getChild();
            if (child != this.tail || head.getCoordinator() == child.getCoordinator()) {
                interfaceC59307w0M14635F22 = null;
            }
            if (interfaceC59307w0M14635F2 == null) {
                interfaceC59307w0M14635F2 = interfaceC59307w0M14635F22;
            }
            c59138b2.m185067c(new ModifierInfo(c59138b.m185078p()[i14], coordinator, interfaceC59307w0M14635F2));
            head = head.getChild();
            i14++;
        }
        return c59138b2.m185072j();
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final AbstractC3386l getOuterCoordinator() {
        return this.outerCoordinator;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final Modifier.AbstractC3066a getTail() {
        return this.tail;
    }

    /* renamed from: q */
    public final boolean m185351q(int mask) {
        return (m185343i() & mask) != 0;
    }

    /* renamed from: r */
    public final boolean m185352r(int type) {
        return (m185343i() & type) != 0;
    }

    /* renamed from: s */
    public final Modifier.AbstractC3066a m185353s(Modifier.AbstractC3066a node, Modifier.AbstractC3066a parent) {
        Modifier.AbstractC3066a child = parent.getChild();
        if (child != null) {
            child.setParent$ui_release(node);
            node.setChild$ui_release(child);
        }
        parent.setChild$ui_release(node);
        node.setParent$ui_release(parent);
        return node;
    }

    /* renamed from: t */
    public final void m185354t() {
        for (Modifier.AbstractC3066a head = getHead(); head != null; head = head.getChild()) {
            head.markAsAttached$ui_release();
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[");
        if (this.head == this.tail) {
            sb4.append("]");
        } else {
            Modifier.AbstractC3066a head = getHead();
            while (true) {
                if (head == null || head == getTail()) {
                    break;
                }
                sb4.append(String.valueOf(head));
                if (head.getChild() == this.tail) {
                    sb4.append("]");
                    break;
                }
                sb4.append(",");
                head = head.getChild();
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: u */
    public final void m185355u() {
        for (Modifier.AbstractC3066a tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.markAsDetached$ui_release();
            }
        }
    }

    /* renamed from: v */
    public final Modifier.AbstractC3066a m185356v() {
        if (!(this.head != C59288n0.f235582a)) {
            C56809a.m177183b("padChain called on already padded chain");
        }
        Modifier.AbstractC3066a abstractC3066a = this.head;
        abstractC3066a.setParent$ui_release(C59288n0.f235582a);
        C59288n0.f235582a.setChild$ui_release(abstractC3066a);
        return C59288n0.f235582a;
    }

    /* renamed from: w */
    public final void m185357w(Modifier.AbstractC3066a start, AbstractC3386l coordinator) {
        for (Modifier.AbstractC3066a parent = start.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == C59288n0.f235582a) {
                LayoutNode layoutNodeM14301q0 = this.layoutNode.m14301q0();
                coordinator.m14670r3(layoutNodeM14301q0 != null ? layoutNodeM14301q0.m14243Q() : null);
                this.outerCoordinator = coordinator;
                return;
            } else {
                if ((C59293p0.m185387a(2) & parent.getKindSet()) != 0) {
                    return;
                }
                parent.updateCoordinator$ui_release(coordinator);
            }
        }
    }

    /* renamed from: x */
    public final Modifier.AbstractC3066a m185358x(Modifier.AbstractC3066a node) {
        Modifier.AbstractC3066a child = node.getChild();
        Modifier.AbstractC3066a parent = node.getParent();
        if (child != null) {
            child.setParent$ui_release(parent);
            node.setChild$ui_release(null);
        }
        if (parent != null) {
            parent.setChild$ui_release(child);
            node.setParent$ui_release(null);
        }
        Intrinsics.m123812g(parent);
        return parent;
    }

    /* renamed from: y */
    public final void m185359y() {
        for (Modifier.AbstractC3066a tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.reset$ui_release();
            }
        }
        m185334A();
        m185355u();
    }

    /* renamed from: z */
    public final void m185360z() {
        for (Modifier.AbstractC3066a head = getHead(); head != null; head = head.getChild()) {
            head.runAttachLifecycle$ui_release();
            if (head.getInsertedNodeAwaitingAttachForInvalidation()) {
                C59295q0.m185388a(head);
            }
            if (head.getUpdatedNodeAwaitingAttachForInvalidation()) {
                C59295q0.m185392e(head);
            }
            head.setInsertedNodeAwaitingAttachForInvalidation$ui_release(false);
            head.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(false);
        }
    }
}
