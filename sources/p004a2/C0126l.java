package p004a2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShadowSpan.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"La2/l;", "Landroid/text/style/CharacterStyle;", "", "color", "", "offsetX", "offsetY", "radius", "<init>", "(IFFF)V", "Landroid/text/TextPaint;", "tp", "", "updateDrawState", "(Landroid/text/TextPaint;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getColor", "()I", "b", "F", "getOffsetX", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getOffsetY", "d", "getRadius", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: a2.l */
/* loaded from: classes.dex */
public final class C0126l extends CharacterStyle {

    /* renamed from: a, reason: from kotlin metadata */
    public final int color;

    /* renamed from: b, reason: from kotlin metadata */
    public final float offsetX;

    /* renamed from: c, reason: from kotlin metadata */
    public final float offsetY;

    /* renamed from: d, reason: from kotlin metadata */
    public final float radius;

    public C0126l(int i14, float f14, float f15, float f16) {
        this.color = i14;
        this.offsetX = f14;
        this.offsetY = f15;
        this.radius = f16;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint tp4) {
        tp4.setShadowLayer(this.radius, this.offsetX, this.offsetY, this.color);
    }
}
