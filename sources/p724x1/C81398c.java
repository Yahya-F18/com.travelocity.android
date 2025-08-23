package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidTextStyle.android.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lx1/a0;", "spanStyle", "Lx1/z;", "paragraphStyle", "Lx1/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/a0;Lx1/z;)Lx1/c0;", "start", "stop", "", "fraction", "b", "(Lx1/z;Lx1/z;F)Lx1/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/a0;Lx1/a0;F)Lx1/a0;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.c */
/* loaded from: classes.dex */
public final class C81398c {
    @NotNull
    /* renamed from: a */
    public static final PlatformTextStyle m257418a(C81395a0 c81395a0, PlatformParagraphStyle platformParagraphStyle) {
        return new PlatformTextStyle(c81395a0, platformParagraphStyle);
    }

    @NotNull
    /* renamed from: b */
    public static final PlatformParagraphStyle m257419b(@NotNull PlatformParagraphStyle platformParagraphStyle, @NotNull PlatformParagraphStyle platformParagraphStyle2, float f14) {
        return platformParagraphStyle.getIncludeFontPadding() == platformParagraphStyle2.getIncludeFontPadding() ? platformParagraphStyle : new PlatformParagraphStyle(((C81408h) C81405f0.m257584d(C81408h.m257595d(platformParagraphStyle.getEmojiSupportMatch()), C81408h.m257595d(platformParagraphStyle2.getEmojiSupportMatch()), f14)).getValue(), ((Boolean) C81405f0.m257584d(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding()), Boolean.valueOf(platformParagraphStyle2.getIncludeFontPadding()), f14)).booleanValue(), null);
    }

    @NotNull
    /* renamed from: c */
    public static final C81395a0 m257420c(@NotNull C81395a0 c81395a0, @NotNull C81395a0 c81395a02, float f14) {
        return c81395a0;
    }
}
