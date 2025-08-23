package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.EnumC1906c0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;

/* compiled from: LazyListLayoutInfo.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u001a\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\tR\u0014\u0010\u001c\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/q;", "", "", "Landroidx/compose/foundation/lazy/l;", "h", "()Ljava/util/List;", "visibleItemsInfo", "", "g", "()I", "viewportStartOffset", "i", "viewportEndOffset", "e", "totalItemsCount", "Ll2/r;", "b", "()J", "viewportSize", "Landroidx/compose/foundation/gestures/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "d", "beforeContentPadding", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "afterContentPadding", PhoneLaunchActivity.TAG, "mainAxisItemSpacing", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.q */
/* loaded from: classes.dex */
public interface InterfaceC2204q {
    @NotNull
    /* renamed from: a */
    default EnumC1906c0 mo7666a() {
        return EnumC1906c0.Vertical;
    }

    /* renamed from: b */
    default long mo7667b() {
        return C42769r.INSTANCE.m134850a();
    }

    /* renamed from: c */
    default int mo7668c() {
        return 0;
    }

    /* renamed from: d */
    default int mo7669d() {
        return 0;
    }

    /* renamed from: e */
    int mo7670e();

    /* renamed from: f */
    default int mo7671f() {
        return 0;
    }

    /* renamed from: g */
    int mo7672g();

    @NotNull
    /* renamed from: h */
    List<InterfaceC2135l> mo7673h();

    /* renamed from: i */
    int mo7674i();
}
