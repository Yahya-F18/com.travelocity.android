package p460o0;

import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.C3056i;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.SlotReader;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53414b1;
import kotlin.C53417c;
import kotlin.C53419c1;
import kotlin.C53421c3;
import kotlin.C53463l0;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53462l;
import kotlin.InterfaceC53514y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.IntRef;

/* compiled from: ComposerChangeListWriter.kt */
@Metadata(m122959d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u00011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJ\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010,\u001a\u00020\u0018¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b3\u0010%J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010\nJ\u0017\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\b¢\u0006\u0004\b8\u0010\nJ\r\u00109\u001a\u00020\b¢\u0006\u0004\b9\u0010\nJ\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\r\u0010;\u001a\u00020\b¢\u0006\u0004\b;\u0010\nJ\u001d\u0010=\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020<¢\u0006\u0004\b=\u0010>J%\u0010A\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020<2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u0018¢\u0006\u0004\bD\u0010%J)\u0010I\u001a\u00020\b2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\b0E2\u0006\u0010H\u001a\u00020F¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bL\u00107J@\u0010R\u001a\u00020\b\"\u0004\b\u0000\u0010M\"\u0004\b\u0001\u0010N2\u0006\u0010)\u001a\u00028\u00012\u001d\u0010Q\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0O¢\u0006\u0002\bP¢\u0006\u0004\bR\u0010SJ\u001d\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bU\u0010\u001cJ%\u0010V\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bV\u0010!J\r\u0010W\u001a\u00020\b¢\u0006\u0004\bW\u0010\nJ\r\u0010X\u001a\u00020\b¢\u0006\u0004\bX\u0010\nJ\u001d\u0010Z\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u0018¢\u0006\u0004\bZ\u0010\u001cJ\r\u0010[\u001a\u00020\b¢\u0006\u0004\b[\u0010\nJ\u0017\u0010\\\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\\\u00107J\u001b\u0010N\u001a\u00020\b2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\b0]¢\u0006\u0004\bN\u0010_J\u001d\u0010b\u001a\u00020\b2\u0006\u0010a\u001a\u00020`2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bb\u0010cJ%\u0010g\u001a\u00020\b2\u000e\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010d2\u0006\u0010f\u001a\u00020`¢\u0006\u0004\bg\u0010hJ/\u0010n\u001a\u00020\b2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010l\u001a\u00020k2\u0006\u0010\u001e\u001a\u00020m2\u0006\u0010\u001d\u001a\u00020m¢\u0006\u0004\bn\u0010oJ%\u0010r\u001a\u00020\b2\u0006\u0010H\u001a\u00020p2\u0006\u0010l\u001a\u00020k2\u0006\u0010q\u001a\u00020m¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020\b¢\u0006\u0004\bt\u0010\nJ!\u0010v\u001a\u00020\b2\u0006\u0010u\u001a\u00020\u00042\n\b\u0002\u0010f\u001a\u0004\u0018\u00010`¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\b¢\u0006\u0004\bx\u0010\nJ\r\u0010y\u001a\u00020\b¢\u0006\u0004\by\u0010\nJ\r\u0010z\u001a\u00020\b¢\u0006\u0004\bz\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010{R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010|\u001a\u0004\b}\u0010~\"\u0004\bM\u0010\u007fR\u0017\u0010\u0080\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u00106R\u0017\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010\u0082\u0001R&\u0010\u0087\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bb\u00106\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0005\b\u0086\u0001\u0010\u000fR\u0017\u0010\u0088\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\u0016R\u0017\u0010\u0089\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\u0016R!\u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bt\u0010\u008b\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010\u0016R\u0017\u0010\u008d\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010\u0016R\u0017\u0010\u008e\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0018\u0010\u0092\u0001\u001a\u00030\u008f\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0014\u0010\u0094\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0085\u0001¨\u0006\u0095\u0001"}, m122960d2 = {"Lo0/b;", "", "Landroidx/compose/runtime/ComposerImpl;", "composer", "Lo0/a;", "changeList", "<init>", "(Landroidx/compose/runtime/ComposerImpl;Lo0/a;)V", "", "B", "()V", "D", "", "useParentSlot", "E", "(Z)V", "m", "Ln0/c;", "anchor", "l", "(Ln0/c;)V", "forParent", "I", "H", "", "removeFrom", "moveCount", "K", "(II)V", UrlParamsAndKeys.destinationKey, UrlParamsAndKeys.originKey, "count", "G", "(III)V", "C", "location", "y", "(I)V", "z", "L", "Ln0/d2;", "value", "O", "(Ln0/d2;)V", "groupSlotIndex", "b0", "(Ljava/lang/Object;I)V", "Y", "(Ljava/lang/Object;Ln0/c;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/c;Ljava/lang/Object;)V", "X", "R", "data", "Z", "(Ljava/lang/Object;)V", "k", "g", "W", "P", "Landroidx/compose/runtime/i;", "t", "(Ln0/c;Landroidx/compose/runtime/i;)V", "Lo0/c;", "fixups", "u", "(Ln0/c;Landroidx/compose/runtime/i;Lo0/c;)V", "offset", Defaults.ABLY_VERSION_PARAM, "Lkotlin/Function1;", "Ln0/l;", "action", "composition", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;Ln0/l;)V", "node", "c0", "T", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "a0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "nodeIndex", "Q", "x", "M", "i", "group", "j", "A", "w", "Lkotlin/Function0;", "effect", "(Lkotlin/jvm/functions/Function0;)V", "Lv0/d;", "effectiveNodeIndexOut", "e", "(Lv0/d;Ln0/c;)V", "", "nodes", "effectiveNodeIndex", "b", "(Ljava/util/List;Lv0/d;)V", "Ln0/b1;", "resolvedState", "Landroidx/compose/runtime/c;", "parentContext", "Ln0/c1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/b1;Landroidx/compose/runtime/c;Ln0/c1;Ln0/c1;)V", "Ln0/y;", "reference", "N", "(Ln0/y;Landroidx/compose/runtime/c;Ln0/c1;)V", "h", "other", "s", "(Lo0/a;Lv0/d;)V", "n", "S", "d", "Landroidx/compose/runtime/ComposerImpl;", "Lo0/a;", "o", "()Lo0/a;", "(Lo0/a;)V", "startedGroup", "Ln0/l0;", "Ln0/l0;", "startedGroups", "p", "()Z", "U", "implicitRootStart", "writersReaderDelta", "pendingUps", "Ln0/c3;", "Ln0/c3;", "pendingDownNodes", "moveFrom", "moveTo", "Landroidx/compose/runtime/h;", "r", "()Landroidx/compose/runtime/h;", "reader", "q", "pastParent", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o0.b */
/* loaded from: classes.dex */
public final class C56447b {

    /* renamed from: n */
    public static final int f223686n = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ComposerImpl composer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C56446a changeList;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean startedGroup;

    /* renamed from: f, reason: from kotlin metadata */
    public int writersReaderDelta;

    /* renamed from: g, reason: from kotlin metadata */
    public int pendingUps;

    /* renamed from: l, reason: from kotlin metadata */
    public int moveCount;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 startedGroups = new C53463l0();

    /* renamed from: e, reason: from kotlin metadata */
    public boolean implicitRootStart = true;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public C53421c3<Object> pendingDownNodes = new C53421c3<>();

    /* renamed from: i, reason: from kotlin metadata */
    public int removeFrom = -1;

    /* renamed from: j, reason: from kotlin metadata */
    public int moveFrom = -1;

    /* renamed from: k, reason: from kotlin metadata */
    public int moveTo = -1;

    public C56447b(@NotNull ComposerImpl composerImpl, @NotNull C56446a c56446a) {
        this.composer = composerImpl;
        this.changeList = c56446a;
    }

    /* renamed from: F */
    public static /* synthetic */ void m175851F(C56447b c56447b, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c56447b.m175857E(z14);
    }

    /* renamed from: J */
    public static /* synthetic */ void m175852J(C56447b c56447b, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c56447b.m175860I(z14);
    }

    /* renamed from: A */
    public final void m175853A() {
        m175859H();
        if (this.pendingDownNodes.m167389d()) {
            this.pendingDownNodes.m167392g();
        } else {
            this.pendingUps++;
        }
    }

    /* renamed from: B */
    public final void m175854B() {
        m175855C();
    }

    /* renamed from: C */
    public final void m175855C() {
        int i14 = this.pendingUps;
        if (i14 > 0) {
            this.changeList.m175823H(i14);
            this.pendingUps = 0;
        }
        if (this.pendingDownNodes.m167389d()) {
            this.changeList.m175835k(this.pendingDownNodes.m167394i());
            this.pendingDownNodes.m167386a();
        }
    }

    /* renamed from: D */
    public final void m175856D() {
        m175852J(this, false, 1, null);
        m175862L();
    }

    /* renamed from: E */
    public final void m175857E(boolean useParentSlot) {
        m175860I(useParentSlot);
    }

    /* renamed from: G */
    public final void m175858G(int to4, int from, int count) {
        m175854B();
        this.changeList.m175845u(to4, from, count);
    }

    /* renamed from: H */
    public final void m175859H() {
        int i14 = this.moveCount;
        if (i14 > 0) {
            int i15 = this.removeFrom;
            if (i15 >= 0) {
                m175861K(i15, i14);
                this.removeFrom = -1;
            } else {
                m175858G(this.moveTo, this.moveFrom, i14);
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    /* renamed from: I */
    public final void m175860I(boolean forParent) {
        int parent = forParent ? m175897r().getParent() : m175897r().getCurrent();
        int i14 = parent - this.writersReaderDelta;
        if (!(i14 >= 0)) {
            C3049b.m12491s("Tried to seek backward");
        }
        if (i14 > 0) {
            this.changeList.m175829e(i14);
            this.writersReaderDelta = parent;
        }
    }

    /* renamed from: K */
    public final void m175861K(int removeFrom, int moveCount) {
        m175854B();
        this.changeList.m175849y(removeFrom, moveCount);
    }

    /* renamed from: L */
    public final void m175862L() {
        SlotReader slotReaderM175897r;
        int parent;
        if (m175897r().getGroupsSize() <= 0 || this.startedGroups.m167484h(-2) == (parent = (slotReaderM175897r = m175897r()).getParent())) {
            return;
        }
        m175892m();
        if (parent > 0) {
            C53417c c53417cM12583a = slotReaderM175897r.m12583a(parent);
            this.startedGroups.m167486j(parent);
            m175891l(c53417cM12583a);
        }
    }

    /* renamed from: M */
    public final void m175863M() {
        m175855C();
        if (this.startedGroup) {
            m175873W();
            m175890k();
        }
    }

    /* renamed from: N */
    public final void m175864N(@NotNull InterfaceC53514y composition, @NotNull AbstractC3050c parentContext, @NotNull C53419c1 reference) {
        this.changeList.m175846v(composition, parentContext, reference);
    }

    /* renamed from: O */
    public final void m175865O(@NotNull InterfaceC53425d2 value) {
        this.changeList.m175847w(value);
    }

    /* renamed from: P */
    public final void m175866P() {
        m175856D();
        this.changeList.m175848x();
        this.writersReaderDelta += m175897r().m12598p();
    }

    /* renamed from: Q */
    public final void m175867Q(int nodeIndex, int count) {
        if (count > 0) {
            if (!(nodeIndex >= 0)) {
                C3049b.m12491s("Invalid remove index " + nodeIndex);
            }
            if (this.removeFrom == nodeIndex) {
                this.moveCount += count;
                return;
            }
            m175859H();
            this.removeFrom = nodeIndex;
            this.moveCount = count;
        }
    }

    /* renamed from: R */
    public final void m175868R() {
        this.changeList.m175850z();
    }

    /* renamed from: S */
    public final void m175869S() {
        this.startedGroup = false;
        this.startedGroups.m167477a();
        this.writersReaderDelta = 0;
    }

    /* renamed from: T */
    public final void m175870T(@NotNull C56446a c56446a) {
        this.changeList = c56446a;
    }

    /* renamed from: U */
    public final void m175871U(boolean z14) {
        this.implicitRootStart = z14;
    }

    /* renamed from: V */
    public final void m175872V(@NotNull Function0<Unit> effect) {
        this.changeList.m175816A(effect);
    }

    /* renamed from: W */
    public final void m175873W() {
        this.changeList.m175817B();
    }

    /* renamed from: X */
    public final void m175874X(int count) {
        if (count > 0) {
            m175856D();
            this.changeList.m175818C(count);
        }
    }

    /* renamed from: Y */
    public final void m175875Y(Object value, @NotNull C53417c anchor, int groupSlotIndex) {
        this.changeList.m175819D(value, anchor, groupSlotIndex);
    }

    /* renamed from: Z */
    public final void m175876Z(Object data) {
        m175851F(this, false, 1, null);
        this.changeList.m175820E(data);
    }

    /* renamed from: a */
    public final void m175877a(@NotNull C53417c anchor, Object value) {
        this.changeList.m175830f(anchor, value);
    }

    /* renamed from: a0 */
    public final <T, V> void m175878a0(V value, @NotNull Function2<? super T, ? super V, Unit> block) {
        m175854B();
        this.changeList.m175821F(value, block);
    }

    /* renamed from: b */
    public final void m175879b(@NotNull List<? extends Object> nodes, @NotNull IntRef effectiveNodeIndex) {
        this.changeList.m175831g(nodes, effectiveNodeIndex);
    }

    /* renamed from: b0 */
    public final void m175880b0(Object value, int groupSlotIndex) {
        m175857E(true);
        this.changeList.m175822G(value, groupSlotIndex);
    }

    /* renamed from: c */
    public final void m175881c(C53414b1 resolvedState, @NotNull AbstractC3050c parentContext, @NotNull C53419c1 from, @NotNull C53419c1 to4) {
        this.changeList.m175832h(resolvedState, parentContext, from, to4);
    }

    /* renamed from: c0 */
    public final void m175882c0(Object node) {
        m175854B();
        this.changeList.m175824I(node);
    }

    /* renamed from: d */
    public final void m175883d() {
        m175851F(this, false, 1, null);
        this.changeList.m175833i();
    }

    /* renamed from: e */
    public final void m175884e(@NotNull IntRef effectiveNodeIndexOut, @NotNull C53417c anchor) {
        m175855C();
        this.changeList.m175834j(effectiveNodeIndexOut, anchor);
    }

    /* renamed from: f */
    public final void m175885f(@NotNull Function1<? super InterfaceC53462l, Unit> action, @NotNull InterfaceC53462l composition) {
        this.changeList.m175836l(action, composition);
    }

    /* renamed from: g */
    public final void m175886g() {
        int parent = m175897r().getParent();
        if (!(this.startedGroups.m167484h(-1) <= parent)) {
            C3049b.m12491s("Missed recording an endGroup");
        }
        if (this.startedGroups.m167484h(-1) == parent) {
            m175851F(this, false, 1, null);
            this.startedGroups.m167485i();
            this.changeList.m175837m();
        }
    }

    /* renamed from: h */
    public final void m175887h() {
        this.changeList.m175838n();
        this.writersReaderDelta = 0;
    }

    /* renamed from: i */
    public final void m175888i() {
        m175859H();
    }

    /* renamed from: j */
    public final void m175889j(int nodeIndex, int group) {
        m175888i();
        m175855C();
        int iM12574N = m175897r().m12570J(group) ? 1 : m175897r().m12574N(group);
        if (iM12574N > 0) {
            m175867Q(nodeIndex, iM12574N);
        }
    }

    /* renamed from: k */
    public final void m175890k() {
        if (this.startedGroup) {
            m175851F(this, false, 1, null);
            m175851F(this, false, 1, null);
            this.changeList.m175837m();
            this.startedGroup = false;
        }
    }

    /* renamed from: l */
    public final void m175891l(C53417c anchor) {
        m175851F(this, false, 1, null);
        this.changeList.m175839o(anchor);
        this.startedGroup = true;
    }

    /* renamed from: m */
    public final void m175892m() {
        if (this.startedGroup || !this.implicitRootStart) {
            return;
        }
        m175851F(this, false, 1, null);
        this.changeList.m175840p();
        this.startedGroup = true;
    }

    /* renamed from: n */
    public final void m175893n() {
        m175855C();
        if (this.startedGroups.m167480d()) {
            return;
        }
        C3049b.m12491s("Missed recording an endGroup()");
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final C56446a getChangeList() {
        return this.changeList;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getImplicitRootStart() {
        return this.implicitRootStart;
    }

    /* renamed from: q */
    public final boolean m175896q() {
        return m175897r().getParent() - this.writersReaderDelta < 0;
    }

    /* renamed from: r */
    public final SlotReader m175897r() {
        return this.composer.getReader();
    }

    /* renamed from: s */
    public final void m175898s(@NotNull C56446a other, IntRef effectiveNodeIndex) {
        this.changeList.m175841q(other, effectiveNodeIndex);
    }

    /* renamed from: t */
    public final void m175899t(@NotNull C53417c anchor, @NotNull C3056i from) {
        m175855C();
        m175856D();
        m175859H();
        this.changeList.m175842r(anchor, from);
    }

    /* renamed from: u */
    public final void m175900u(@NotNull C53417c anchor, @NotNull C3056i from, @NotNull C56448c fixups) {
        m175855C();
        m175856D();
        m175859H();
        this.changeList.m175843s(anchor, from, fixups);
    }

    /* renamed from: v */
    public final void m175901v(int offset) {
        m175856D();
        this.changeList.m175844t(offset);
    }

    /* renamed from: w */
    public final void m175902w(Object node) {
        m175859H();
        this.pendingDownNodes.m167393h(node);
    }

    /* renamed from: x */
    public final void m175903x(int from, int to4, int count) {
        if (count > 0) {
            int i14 = this.moveCount;
            if (i14 > 0 && this.moveFrom == from - i14 && this.moveTo == to4 - i14) {
                this.moveCount = i14 + count;
                return;
            }
            m175859H();
            this.moveFrom = from;
            this.moveTo = to4;
            this.moveCount = count;
        }
    }

    /* renamed from: y */
    public final void m175904y(int location) {
        this.writersReaderDelta += location - m175897r().getCurrent();
    }

    /* renamed from: z */
    public final void m175905z(int location) {
        this.writersReaderDelta = location;
    }
}
