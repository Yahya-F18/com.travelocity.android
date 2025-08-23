package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.C2158e0;
import androidx.compose.p019ui.layout.InterfaceC3292a1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53473n2;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84454k;

/* compiled from: LazyLayoutPinnableItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR+\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR/\u0010%\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b#\u0010$R/\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u001a\u0004\b!\u0010&\"\u0004\b'\u0010(R(\u0010,\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010&\"\u0004\b+\u0010(¨\u0006-"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/c0;", "Landroidx/compose/ui/layout/a1;", "Landroidx/compose/ui/layout/a1$a;", "Landroidx/compose/foundation/lazy/layout/e0$a;", "", Element.JSON_PROPERTY_KEY, "Landroidx/compose/foundation/lazy/layout/e0;", "pinnedItemList", "<init>", "(Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/e0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/layout/a1$a;", "", "release", "()V", PhoneLaunchActivity.TAG, "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "b", "Landroidx/compose/foundation/lazy/layout/e0;", "", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/f1;", "getIndex", "()I", "g", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "j", "pinsCount", "e", "Ln0/i1;", "h", "(Landroidx/compose/ui/layout/a1$a;)V", "parentHandle", "()Landroidx/compose/ui/layout/a1;", "k", "(Landroidx/compose/ui/layout/a1;)V", "_parentPinnableContainer", "value", "i", "parentPinnableContainer", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.c0 */
/* loaded from: classes.dex */
public final class C2154c0 implements InterfaceC3292a1, InterfaceC3292a1.a, C2158e0.a {

    /* renamed from: a, reason: from kotlin metadata */
    public final Object key;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2158e0 pinnedItemList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 index = C53473n2.m167575a(-1);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 pinsCount = C53473n2.m167575a(0);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 parentHandle = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _parentPinnableContainer = C53513x2.m167685f(null, null, 2, null);

    public C2154c0(Object obj, @NotNull C2158e0 c2158e0) {
        this.key = obj;
        this.pinnedItemList = c2158e0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3292a1
    @NotNull
    /* renamed from: a */
    public InterfaceC3292a1.a mo8021a() {
        if (m8024d() == 0) {
            this.pinnedItemList.m8043p(this);
            InterfaceC3292a1 interfaceC3292a1M8023c = m8023c();
            m8028h(interfaceC3292a1M8023c != null ? interfaceC3292a1M8023c.mo8021a() : null);
        }
        m8030j(m8024d() + 1);
        return this;
    }

    /* renamed from: b */
    public final InterfaceC3292a1.a m8022b() {
        return (InterfaceC3292a1.a) this.parentHandle.getValue();
    }

    /* renamed from: c */
    public final InterfaceC3292a1 m8023c() {
        return m8025e();
    }

    /* renamed from: d */
    public final int m8024d() {
        return this.pinsCount.getIntValue();
    }

    /* renamed from: e */
    public final InterfaceC3292a1 m8025e() {
        return (InterfaceC3292a1) this._parentPinnableContainer.getValue();
    }

    /* renamed from: f */
    public final void m8026f() {
        int iM8024d = m8024d();
        for (int i14 = 0; i14 < iM8024d; i14++) {
            release();
        }
    }

    /* renamed from: g */
    public void m8027g(int i14) {
        this.index.setIntValue(i14);
    }

    @Override // androidx.compose.foundation.lazy.layout.C2158e0.a
    public int getIndex() {
        return this.index.getIntValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.C2158e0.a
    public Object getKey() {
        return this.key;
    }

    /* renamed from: h */
    public final void m8028h(InterfaceC3292a1.a aVar) {
        this.parentHandle.setValue(aVar);
    }

    /* renamed from: i */
    public final void m8029i(InterfaceC3292a1 interfaceC3292a1) {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            if (interfaceC3292a1 != m8025e()) {
                m8031k(interfaceC3292a1);
                if (m8024d() > 0) {
                    InterfaceC3292a1.a aVarM8022b = m8022b();
                    if (aVarM8022b != null) {
                        aVarM8022b.release();
                    }
                    m8028h(interfaceC3292a1 != null ? interfaceC3292a1.mo8021a() : null);
                }
            }
            Unit unit = Unit.f159932a;
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }

    /* renamed from: j */
    public final void m8030j(int i14) {
        this.pinsCount.setIntValue(i14);
    }

    /* renamed from: k */
    public final void m8031k(InterfaceC3292a1 interfaceC3292a1) {
        this._parentPinnableContainer.setValue(interfaceC3292a1);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3292a1.a
    public void release() {
        if (m8024d() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        m8030j(m8024d() - 1);
        if (m8024d() == 0) {
            this.pinnedItemList.m8044q(this);
            InterfaceC3292a1.a aVarM8022b = m8022b();
            if (aVarM8022b != null) {
                aVarM8022b.release();
            }
            m8028h(null);
        }
    }
}
