package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.EnumC42771t;

/* compiled from: MeasuredPage.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u00100\u001a\u0004\b,\u00101R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00102R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00103R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00104R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0017\u0010:\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010'\u001a\u0004\b*\u0010)R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010\u0018\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00028\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b@\u0010'\u001a\u0004\bA\u0010)R\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010'R\u0018\u0010E\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010D\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006F"}, m122960d2 = {"Landroidx/compose/foundation/pager/d;", "Landroidx/compose/foundation/pager/e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "size", "", "Landroidx/compose/ui/layout/c1;", "placeables", "Ll2/n;", "visualOffset", "", Element.JSON_PROPERTY_KEY, "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Ll2/t;", "layoutDirection", "", "reverseLayout", "<init>", "(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/c0;Landroidx/compose/ui/c$b;Landroidx/compose/ui/c$c;Ll2/t;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "offset", "layoutWidth", "layoutHeight", "", "h", "(III)V", "Landroidx/compose/ui/layout/c1$a;", "scope", "g", "(Landroidx/compose/ui/layout/c1$a;)V", "delta", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "e", "(I)J", "I", "getIndex", "()I", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "d", "J", "Ljava/lang/Object;", "()Ljava/lang/Object;", "Landroidx/compose/ui/c$b;", "Landroidx/compose/ui/c$c;", "Ll2/t;", "i", "Z", "j", "isVertical", "k", "crossAxisSize", "", "l", "[I", "placeableOffsets", "<set-?>", "m", "getOffset", "n", "mainAxisLayoutSize", "(Landroidx/compose/ui/layout/c1;)I", "mainAxisSize", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.d */
/* loaded from: classes.dex */
public final class C2279d implements InterfaceC2280e {

    /* renamed from: a, reason: from kotlin metadata */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata */
    public final int size;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC3298c1> placeables;

    /* renamed from: d, reason: from kotlin metadata */
    public final long visualOffset;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object key;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC3070c.b horizontalAlignment;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC3070c.c verticalAlignment;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EnumC42771t layoutDirection;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean reverseLayout;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: k, reason: from kotlin metadata */
    public final int crossAxisSize;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final int[] placeableOffsets;

    /* renamed from: m, reason: from kotlin metadata */
    public int offset;

    /* renamed from: n, reason: from kotlin metadata */
    public int mainAxisLayoutSize;

    public /* synthetic */ C2279d(int i14, int i15, List list, long j14, Object obj, EnumC1906c0 enumC1906c0, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, EnumC42771t enumC42771t, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, list, j14, obj, enumC1906c0, bVar, cVar, enumC42771t, z14);
    }

    /* renamed from: a */
    public final void m8551a(int delta) {
        this.offset = getOffset() + delta;
        int length = this.placeableOffsets.length;
        for (int i14 = 0; i14 < length; i14++) {
            boolean z14 = this.isVertical;
            if ((z14 && i14 % 2 == 1) || (!z14 && i14 % 2 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i14] = iArr[i14] + delta;
            }
        }
    }

    /* renamed from: b, reason: from getter */
    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public Object getKey() {
        return this.key;
    }

    /* renamed from: d */
    public final int m8554d(AbstractC3298c1 abstractC3298c1) {
        return this.isVertical ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    /* renamed from: e */
    public final long m8555e(int index) {
        int[] iArr = this.placeableOffsets;
        int i14 = index * 2;
        return C42766o.m134819a(iArr[i14], iArr[i14 + 1]);
    }

    /* renamed from: f, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: g */
    public final void m8557g(@NotNull AbstractC3298c1.a scope) {
        AbstractC3298c1.a aVar;
        int iM134810j;
        int iM134811k;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int size = this.placeables.size();
        int i14 = 0;
        while (i14 < size) {
            AbstractC3298c1 abstractC3298c1 = this.placeables.get(i14);
            long jM8555e = m8555e(i14);
            if (this.reverseLayout) {
                if (this.isVertical) {
                    iM134810j = C42765n.m134810j(jM8555e);
                } else {
                    iM134810j = (this.mainAxisLayoutSize - C42765n.m134810j(jM8555e)) - m8554d(abstractC3298c1);
                }
                if (this.isVertical) {
                    iM134811k = (this.mainAxisLayoutSize - C42765n.m134811k(jM8555e)) - m8554d(abstractC3298c1);
                } else {
                    iM134811k = C42765n.m134811k(jM8555e);
                }
                jM8555e = C42766o.m134819a(iM134810j, iM134811k);
            }
            long jM134814n = C42765n.m134814n(jM8555e, this.visualOffset);
            if (this.isVertical) {
                aVar = scope;
                AbstractC3298c1.a.m14012z(aVar, abstractC3298c1, jM134814n, 0.0f, null, 6, null);
            } else {
                aVar = scope;
                AbstractC3298c1.a.m14009t(aVar, abstractC3298c1, jM134814n, 0.0f, null, 6, null);
            }
            i14++;
            scope = aVar;
        }
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2280e
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2280e
    public int getOffset() {
        return this.offset;
    }

    /* renamed from: h */
    public final void m8558h(int offset, int layoutWidth, int layoutHeight) {
        int i14;
        this.offset = offset;
        this.mainAxisLayoutSize = this.isVertical ? layoutHeight : layoutWidth;
        List<AbstractC3298c1> list = this.placeables;
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC3298c1 abstractC3298c1 = list.get(i15);
            int i16 = i15 * 2;
            if (this.isVertical) {
                int[] iArr = this.placeableOffsets;
                InterfaceC3070c.b bVar = this.horizontalAlignment;
                if (bVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                iArr[i16] = bVar.mo12813a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), layoutWidth, this.layoutDirection);
                this.placeableOffsets[i16 + 1] = offset;
                i14 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else {
                int[] iArr2 = this.placeableOffsets;
                iArr2[i16] = offset;
                int i17 = i16 + 1;
                InterfaceC3070c.c cVar = this.verticalAlignment;
                if (cVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                iArr2[i17] = cVar.mo12814a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), layoutHeight);
                i14 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }
            offset += i14;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2279d(int i14, int i15, List<? extends AbstractC3298c1> list, long j14, Object obj, EnumC1906c0 enumC1906c0, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, EnumC42771t enumC42771t, boolean z14) {
        this.index = i14;
        this.size = i15;
        this.placeables = list;
        this.visualOffset = j14;
        this.key = obj;
        this.horizontalAlignment = bVar;
        this.verticalAlignment = cVar;
        this.layoutDirection = enumC42771t;
        this.reverseLayout = z14;
        this.isVertical = enumC1906c0 == EnumC1906c0.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i16 = 0; i16 < size; i16++) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) list.get(i16);
            iMax = Math.max(iMax, !this.isVertical ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        }
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
    }
}
