package androidx.compose.p019ui.platform;

import android.content.ClipData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidClipboardManager.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/platform/y0;", "", "Landroid/content/ClipData;", "clipData", "<init>", "(Landroid/content/ClipData;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/ClipData;", "()Landroid/content/ClipData;", "Landroidx/compose/ui/platform/z0;", "b", "()Landroidx/compose/ui/platform/z0;", "clipMetadata", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.y0 */
/* loaded from: classes.dex */
public final class C3550y0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ClipData clipData;

    public C3550y0(@NotNull ClipData clipData) {
        this.clipData = clipData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClipData getClipData() {
        return this.clipData;
    }

    @NotNull
    /* renamed from: b */
    public final C3554z0 m15371b() {
        return C3486k.m15101d(this.clipData.getDescription());
    }
}
