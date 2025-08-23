package com.expedia.bookings.enums;

import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyListItemStyle.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u001f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0011\u0010#\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0011\u0010%\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u0011\u0010'\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0014R\u0011\u0010)\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0014R\u0011\u0010+\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014R\u0011\u0010-\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0014R\u0011\u0010/\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0014R\u0011\u00101\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0014R\u0011\u00103\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0014R\u0011\u00105\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0014R\u0011\u00107\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0014R\u0011\u00109\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0014¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/enums/UDSTypographyListItemStyle;", "", "<init>", "()V", "listPaddingTop", "", "listPaddingTopFirstElement", "color", "iconXS", "iconS", "iconM", "list200BaseAttrs", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "list200Attrs", "list200FirstElementAttrs", "list300BaseAttrs", "list300Attrs", "list300FirstElementAttrs", "List200", "getList200", "()Lcom/expedia/bookings/data/UDSTypographyAttrs;", "List200Numbers", "getList200Numbers", "List200Bullets", "getList200Bullets", "List200IconXS", "getList200IconXS", "List200IconS", "getList200IconS", "ListFirstElement200", "getListFirstElement200", "ListFirstElement200Numbers", "getListFirstElement200Numbers", "ListFirstElement200Bullets", "getListFirstElement200Bullets", "ListFirstElement200IconXS", "getListFirstElement200IconXS", "ListFirstElement200IconS", "getListFirstElement200IconS", "List300", "getList300", "List300Numbers", "getList300Numbers", "List300Bullets", "getList300Bullets", "List300IconS", "getList300IconS", "List300IconM", "getList300IconM", "ListFirstElement300", "getListFirstElement300", "ListFirstElement300Numbers", "getListFirstElement300Numbers", "ListFirstElement300Bullets", "getListFirstElement300Bullets", "ListFirstElement300IconS", "getListFirstElement300IconS", "ListFirstElement300IconM", "getListFirstElement300IconM", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UDSTypographyListItemStyle {

    @NotNull
    public static final UDSTypographyListItemStyle INSTANCE = new UDSTypographyListItemStyle();

    @NotNull
    private static final UDSTypographyAttrs List200;

    @NotNull
    private static final UDSTypographyAttrs List200Bullets;

    @NotNull
    private static final UDSTypographyAttrs List200IconS;

    @NotNull
    private static final UDSTypographyAttrs List200IconXS;

    @NotNull
    private static final UDSTypographyAttrs List200Numbers;

    @NotNull
    private static final UDSTypographyAttrs List300;

    @NotNull
    private static final UDSTypographyAttrs List300Bullets;

    @NotNull
    private static final UDSTypographyAttrs List300IconM;

    @NotNull
    private static final UDSTypographyAttrs List300IconS;

    @NotNull
    private static final UDSTypographyAttrs List300Numbers;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement200;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement200Bullets;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement200IconS;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement200IconXS;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement200Numbers;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement300;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement300Bullets;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement300IconM;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement300IconS;

    @NotNull
    private static final UDSTypographyAttrs ListFirstElement300Numbers;
    private static final int color;
    private static final int iconM;
    private static final int iconS;
    private static final int iconXS;

    @NotNull
    private static final UDSTypographyAttrs list200Attrs;

    @NotNull
    private static final UDSTypographyAttrs list200BaseAttrs;

    @NotNull
    private static final UDSTypographyAttrs list200FirstElementAttrs;

    @NotNull
    private static final UDSTypographyAttrs list300Attrs;

    @NotNull
    private static final UDSTypographyAttrs list300BaseAttrs;

    @NotNull
    private static final UDSTypographyAttrs list300FirstElementAttrs;
    private static final int listPaddingTop;
    private static final int listPaddingTopFirstElement;

    static {
        int i14 = C18515R.dimen.typography__list__default__spacing_outer_top;
        listPaddingTop = i14;
        int i15 = C18515R.dimen.typography__list__first_child__spacing_outer_top;
        listPaddingTopFirstElement = i15;
        int i16 = C18515R.color.typography__list__text_color;
        color = i16;
        int i17 = C18515R.dimen.icon__xs__sizing;
        iconXS = i17;
        int i18 = C18515R.dimen.icon__s__sizing;
        iconS = i18;
        int i19 = C18515R.dimen.icon__m__sizing;
        iconM = i19;
        UDSTypographyAttrs uDSTypographyAttrs = new UDSTypographyAttrs(null, null, C18515R.style.TextTypographyListType200, i16, null, null, null, null, null, null, Integer.valueOf(C18515R.dimen.typography__list__type_200__font_leading), null, null, null, false, false, 64499, null);
        list200BaseAttrs = uDSTypographyAttrs;
        UDSTypographyAttrs uDSTypographyAttrsCopy = uDSTypographyAttrs.copy((49103 & 1) != 0 ? uDSTypographyAttrs.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs.paddingTop : Integer.valueOf(i14), (49103 & 32) != 0 ? uDSTypographyAttrs.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs.textSelectable : false);
        list200Attrs = uDSTypographyAttrsCopy;
        UDSTypographyAttrs uDSTypographyAttrsCopy2 = uDSTypographyAttrs.copy((49103 & 1) != 0 ? uDSTypographyAttrs.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs.paddingTop : Integer.valueOf(i15), (49103 & 32) != 0 ? uDSTypographyAttrs.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs.textSelectable : false);
        list200FirstElementAttrs = uDSTypographyAttrsCopy2;
        UDSTypographyAttrs uDSTypographyAttrs2 = new UDSTypographyAttrs(null, null, C18515R.style.TextTypographyListType300, i16, null, null, null, null, null, null, Integer.valueOf(C18515R.dimen.typography__list__type_300__font_leading), null, null, null, false, false, 64499, null);
        list300BaseAttrs = uDSTypographyAttrs2;
        UDSTypographyAttrs uDSTypographyAttrsCopy3 = uDSTypographyAttrs2.copy((49103 & 1) != 0 ? uDSTypographyAttrs2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs2.paddingTop : Integer.valueOf(i14), (49103 & 32) != 0 ? uDSTypographyAttrs2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs2.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs2.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs2.textSelectable : false);
        list300Attrs = uDSTypographyAttrsCopy3;
        UDSTypographyAttrs uDSTypographyAttrsCopy4 = uDSTypographyAttrs2.copy((49103 & 1) != 0 ? uDSTypographyAttrs2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs2.paddingTop : Integer.valueOf(i15), (49103 & 32) != 0 ? uDSTypographyAttrs2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs2.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs2.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs2.textSelectable : false);
        list300FirstElementAttrs = uDSTypographyAttrsCopy4;
        ListContentType listContentType = ListContentType.DEFAULT;
        List200 = uDSTypographyAttrsCopy.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy.listContentType : listContentType, (49103 & 512) != 0 ? uDSTypographyAttrsCopy.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy.textSelectable : false);
        ListContentType listContentType2 = ListContentType.NUMBERS;
        List200Numbers = uDSTypographyAttrsCopy.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy.listContentType : listContentType2, (49103 & 512) != 0 ? uDSTypographyAttrsCopy.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy.textSelectable : false);
        ListContentType listContentType3 = ListContentType.BULLETS;
        List200Bullets = uDSTypographyAttrsCopy.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy.listContentType : listContentType3, (49103 & 512) != 0 ? uDSTypographyAttrsCopy.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy.textSelectable : false);
        ListContentType listContentType4 = ListContentType.ICON;
        List200IconXS = uDSTypographyAttrsCopy.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy.iconSize : Integer.valueOf(i17), (49103 & 256) != 0 ? uDSTypographyAttrsCopy.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy.textSelectable : false);
        List200IconS = uDSTypographyAttrsCopy.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy.iconSize : Integer.valueOf(i18), (49103 & 256) != 0 ? uDSTypographyAttrsCopy.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy.textSelectable : false);
        ListFirstElement200 = uDSTypographyAttrsCopy2.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy2.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy2.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy2.listContentType : listContentType, (49103 & 512) != 0 ? uDSTypographyAttrsCopy2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy2.textSelectable : false);
        ListFirstElement200Numbers = uDSTypographyAttrsCopy2.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy2.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy2.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy2.listContentType : listContentType2, (49103 & 512) != 0 ? uDSTypographyAttrsCopy2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy2.textSelectable : false);
        ListFirstElement200Bullets = uDSTypographyAttrsCopy2.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy2.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy2.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy2.listContentType : listContentType3, (49103 & 512) != 0 ? uDSTypographyAttrsCopy2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy2.textSelectable : false);
        ListFirstElement200IconXS = uDSTypographyAttrsCopy2.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy2.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy2.iconSize : Integer.valueOf(i17), (49103 & 256) != 0 ? uDSTypographyAttrsCopy2.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy2.textSelectable : false);
        ListFirstElement200IconS = uDSTypographyAttrsCopy2.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy2.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy2.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy2.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy2.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy2.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy2.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy2.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy2.iconSize : Integer.valueOf(i18), (49103 & 256) != 0 ? uDSTypographyAttrsCopy2.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy2.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy2.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy2.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy2.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy2.textSelectable : false);
        List300 = uDSTypographyAttrsCopy3.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy3.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy3.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy3.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy3.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy3.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy3.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy3.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy3.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy3.listContentType : listContentType, (49103 & 512) != 0 ? uDSTypographyAttrsCopy3.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy3.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy3.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy3.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy3.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy3.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy3.textSelectable : false);
        List300Numbers = uDSTypographyAttrsCopy3.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy3.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy3.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy3.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy3.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy3.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy3.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy3.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy3.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy3.listContentType : listContentType2, (49103 & 512) != 0 ? uDSTypographyAttrsCopy3.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy3.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy3.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy3.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy3.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy3.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy3.textSelectable : false);
        List300Bullets = uDSTypographyAttrsCopy3.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy3.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy3.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy3.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy3.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy3.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy3.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy3.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy3.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy3.listContentType : listContentType3, (49103 & 512) != 0 ? uDSTypographyAttrsCopy3.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy3.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy3.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy3.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy3.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy3.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy3.textSelectable : false);
        List300IconS = uDSTypographyAttrsCopy3.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy3.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy3.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy3.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy3.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy3.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy3.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy3.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy3.iconSize : Integer.valueOf(i18), (49103 & 256) != 0 ? uDSTypographyAttrsCopy3.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy3.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy3.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy3.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy3.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy3.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy3.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy3.textSelectable : false);
        List300IconM = uDSTypographyAttrsCopy3.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy3.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy3.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy3.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy3.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy3.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy3.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy3.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy3.iconSize : Integer.valueOf(i19), (49103 & 256) != 0 ? uDSTypographyAttrsCopy3.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy3.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy3.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy3.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy3.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy3.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy3.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy3.textSelectable : false);
        ListFirstElement300 = uDSTypographyAttrsCopy4.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy4.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy4.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy4.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy4.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy4.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy4.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy4.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy4.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy4.listContentType : listContentType, (49103 & 512) != 0 ? uDSTypographyAttrsCopy4.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy4.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy4.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy4.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy4.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy4.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy4.textSelectable : false);
        ListFirstElement300Numbers = uDSTypographyAttrsCopy4.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy4.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy4.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy4.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy4.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy4.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy4.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy4.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy4.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy4.listContentType : listContentType2, (49103 & 512) != 0 ? uDSTypographyAttrsCopy4.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy4.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy4.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy4.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy4.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy4.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy4.textSelectable : false);
        ListFirstElement300Bullets = uDSTypographyAttrsCopy4.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy4.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy4.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy4.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy4.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy4.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy4.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy4.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy4.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrsCopy4.listContentType : listContentType3, (49103 & 512) != 0 ? uDSTypographyAttrsCopy4.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy4.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy4.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy4.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy4.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy4.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy4.textSelectable : false);
        ListFirstElement300IconS = uDSTypographyAttrsCopy4.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy4.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy4.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy4.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy4.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy4.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy4.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy4.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy4.iconSize : Integer.valueOf(i18), (49103 & 256) != 0 ? uDSTypographyAttrsCopy4.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy4.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy4.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy4.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy4.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy4.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy4.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy4.textSelectable : false);
        ListFirstElement300IconM = uDSTypographyAttrsCopy4.copy((49103 & 1) != 0 ? uDSTypographyAttrsCopy4.text : null, (49103 & 2) != 0 ? uDSTypographyAttrsCopy4.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrsCopy4.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrsCopy4.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrsCopy4.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrsCopy4.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrsCopy4.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrsCopy4.iconSize : Integer.valueOf(i19), (49103 & 256) != 0 ? uDSTypographyAttrsCopy4.listContentType : listContentType4, (49103 & 512) != 0 ? uDSTypographyAttrsCopy4.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrsCopy4.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrsCopy4.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrsCopy4.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrsCopy4.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrsCopy4.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrsCopy4.textSelectable : false);
    }

    private UDSTypographyListItemStyle() {
    }

    @NotNull
    public final UDSTypographyAttrs getList200() {
        return List200;
    }

    @NotNull
    public final UDSTypographyAttrs getList200Bullets() {
        return List200Bullets;
    }

    @NotNull
    public final UDSTypographyAttrs getList200IconS() {
        return List200IconS;
    }

    @NotNull
    public final UDSTypographyAttrs getList200IconXS() {
        return List200IconXS;
    }

    @NotNull
    public final UDSTypographyAttrs getList200Numbers() {
        return List200Numbers;
    }

    @NotNull
    public final UDSTypographyAttrs getList300() {
        return List300;
    }

    @NotNull
    public final UDSTypographyAttrs getList300Bullets() {
        return List300Bullets;
    }

    @NotNull
    public final UDSTypographyAttrs getList300IconM() {
        return List300IconM;
    }

    @NotNull
    public final UDSTypographyAttrs getList300IconS() {
        return List300IconS;
    }

    @NotNull
    public final UDSTypographyAttrs getList300Numbers() {
        return List300Numbers;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement200() {
        return ListFirstElement200;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement200Bullets() {
        return ListFirstElement200Bullets;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement200IconS() {
        return ListFirstElement200IconS;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement200IconXS() {
        return ListFirstElement200IconXS;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement200Numbers() {
        return ListFirstElement200Numbers;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement300() {
        return ListFirstElement300;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement300Bullets() {
        return ListFirstElement300Bullets;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement300IconM() {
        return ListFirstElement300IconM;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement300IconS() {
        return ListFirstElement300IconS;
    }

    @NotNull
    public final UDSTypographyAttrs getListFirstElement300Numbers() {
        return ListFirstElement300Numbers;
    }
}
