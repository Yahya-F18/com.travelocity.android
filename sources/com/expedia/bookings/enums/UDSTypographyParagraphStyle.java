package com.expedia.bookings.enums;

import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyParagraphStyle.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/enums/UDSTypographyParagraphStyle;", "", "<init>", "()V", "defaultSpacing", "", "firstChildSpacing", "color", "style200", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "style300", "ParagraphFirstElement200", "getParagraphFirstElement200", "()Lcom/expedia/bookings/data/UDSTypographyAttrs;", "ParagraphFirstElement300", "getParagraphFirstElement300", "Paragraph200", "getParagraph200", "Paragraph300", "getParagraph300", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UDSTypographyParagraphStyle {

    @NotNull
    public static final UDSTypographyParagraphStyle INSTANCE = new UDSTypographyParagraphStyle();

    @NotNull
    private static final UDSTypographyAttrs Paragraph200;

    @NotNull
    private static final UDSTypographyAttrs Paragraph300;

    @NotNull
    private static final UDSTypographyAttrs ParagraphFirstElement200;

    @NotNull
    private static final UDSTypographyAttrs ParagraphFirstElement300;
    private static final int color;
    private static final int defaultSpacing;
    private static final int firstChildSpacing;

    @NotNull
    private static final UDSTypographyAttrs style200;

    @NotNull
    private static final UDSTypographyAttrs style300;

    static {
        int i14 = C18515R.dimen.typography__paragraph__default__spacing_outer_top;
        defaultSpacing = i14;
        int i15 = C18515R.dimen.typography__paragraph__first_child__spacing_outer_top;
        firstChildSpacing = i15;
        int i16 = C18515R.color.typography__paragraph__text_color;
        color = i16;
        UDSTypographyAttrs uDSTypographyAttrs = new UDSTypographyAttrs(null, null, C18515R.style.TextTypographyParagraphType200, i16, null, null, null, null, null, null, Integer.valueOf(C18515R.dimen.typography__paragraph__type_200__font_leading), null, null, null, false, false, 64499, null);
        style200 = uDSTypographyAttrs;
        UDSTypographyAttrs uDSTypographyAttrs2 = new UDSTypographyAttrs(null, null, C18515R.style.TextTypographyParagraphType300, i16, null, null, null, null, null, null, Integer.valueOf(C18515R.dimen.typography__paragraph__type_300__font_leading), null, null, null, false, false, 64499, null);
        style300 = uDSTypographyAttrs2;
        ParagraphFirstElement200 = uDSTypographyAttrs.copy((49103 & 1) != 0 ? uDSTypographyAttrs.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs.paddingTop : Integer.valueOf(i15), (49103 & 32) != 0 ? uDSTypographyAttrs.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs.textSelectable : false);
        ParagraphFirstElement300 = uDSTypographyAttrs2.copy((49103 & 1) != 0 ? uDSTypographyAttrs2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs2.paddingTop : Integer.valueOf(i15), (49103 & 32) != 0 ? uDSTypographyAttrs2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs2.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs2.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs2.textSelectable : false);
        Paragraph200 = uDSTypographyAttrs.copy((49103 & 1) != 0 ? uDSTypographyAttrs.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs.paddingTop : Integer.valueOf(i14), (49103 & 32) != 0 ? uDSTypographyAttrs.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs.textSelectable : false);
        Paragraph300 = uDSTypographyAttrs2.copy((49103 & 1) != 0 ? uDSTypographyAttrs2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs2.paddingTop : Integer.valueOf(i14), (49103 & 32) != 0 ? uDSTypographyAttrs2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs2.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs2.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs2.textSelectable : false);
    }

    private UDSTypographyParagraphStyle() {
    }

    @NotNull
    public final UDSTypographyAttrs getParagraph200() {
        return Paragraph200;
    }

    @NotNull
    public final UDSTypographyAttrs getParagraph300() {
        return Paragraph300;
    }

    @NotNull
    public final UDSTypographyAttrs getParagraphFirstElement200() {
        return ParagraphFirstElement200;
    }

    @NotNull
    public final UDSTypographyAttrs getParagraphFirstElement300() {
        return ParagraphFirstElement300;
    }
}
