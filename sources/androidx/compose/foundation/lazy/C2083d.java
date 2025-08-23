package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53473n2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;

/* compiled from: LazyItemScopeImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJC\u0010\u0016\u001a\u00020\n*\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00112\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/lazy/d;", "Landroidx/compose/foundation/lazy/c;", "<init>", "()V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "k", "(II)V", "Landroidx/compose/ui/Modifier;", "", "fraction", "j", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "h", PhoneLaunchActivity.TAG, "Lv/n0;", "fadeInSpec", "Ll2/n;", "placementSpec", "fadeOutSpec", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lv/n0;Lv/n0;Lv/n0;)Landroidx/compose/ui/Modifier;", "Ln0/f1;", "Ln0/f1;", "maxWidthState", "b", "maxHeightState", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.d */
/* loaded from: classes.dex */
public final class C2083d implements InterfaceC2082c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53434f1 maxWidthState = C53473n2.m167575a(Integer.MAX_VALUE);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53434f1 maxHeightState = C53473n2.m167575a(Integer.MAX_VALUE);

    @Override // androidx.compose.foundation.lazy.InterfaceC2082c
    @NotNull
    /* renamed from: a */
    public Modifier mo7750a(@NotNull Modifier modifier, InterfaceC76931n0<Float> interfaceC76931n0, InterfaceC76931n0<C42765n> interfaceC76931n02, InterfaceC76931n0<Float> interfaceC76931n03) {
        return (interfaceC76931n0 == null && interfaceC76931n02 == null && interfaceC76931n03 == null) ? modifier : modifier.then(new LazyLayoutAnimateItemElement(interfaceC76931n0, interfaceC76931n02, interfaceC76931n03));
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2082c
    @NotNull
    /* renamed from: f */
    public Modifier mo7752f(@NotNull Modifier modifier, float f14) {
        return modifier.then(new ParentSizeElement(f14, null, this.maxHeightState, "fillParentMaxHeight", 2, null));
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2082c
    @NotNull
    /* renamed from: h */
    public Modifier mo7753h(@NotNull Modifier modifier, float f14) {
        return modifier.then(new ParentSizeElement(f14, this.maxWidthState, null, "fillParentMaxWidth", 4, null));
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2082c
    @NotNull
    /* renamed from: j */
    public Modifier mo7754j(@NotNull Modifier modifier, float f14) {
        return modifier.then(new ParentSizeElement(f14, this.maxWidthState, this.maxHeightState, "fillParentMaxSize"));
    }

    /* renamed from: k */
    public final void m7755k(int width, int height) {
        this.maxWidthState.setIntValue(width);
        this.maxHeightState.setIntValue(height);
    }
}
