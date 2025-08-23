package b53;

import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.bookings.enums.ListContentType;
import com.expedia.bookings.enums.UDSTypographyHeadingStyle;
import com.expedia.bookings.enums.UDSTypographyListItemStyle;
import com.expedia.bookings.enums.UDSTypographyParagraphStyle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.tokens.C18515R;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGTypographyBaseStyles.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b&\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006("}, m122960d2 = {"Lb53/a;", "", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "attrs", "<init>", "(Ljava/lang/String;ILcom/expedia/bookings/data/UDSTypographyAttrs;)V", "d", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "b", "()Lcom/expedia/bookings/data/UDSTypographyAttrs;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b53.a */
/* loaded from: classes3.dex */
public final class EnumC6044a {

    /* renamed from: A */
    public static final EnumC6044a f31660A;

    /* renamed from: B */
    public static final EnumC6044a f31661B;

    /* renamed from: C */
    public static final EnumC6044a f31662C;

    /* renamed from: D */
    public static final EnumC6044a f31663D;

    /* renamed from: E */
    public static final EnumC6044a f31664E;

    /* renamed from: F */
    public static final EnumC6044a f31665F;

    /* renamed from: G */
    public static final EnumC6044a f31666G;

    /* renamed from: H */
    public static final EnumC6044a f31667H;

    /* renamed from: I */
    public static final /* synthetic */ EnumC6044a[] f31668I;

    /* renamed from: J */
    public static final /* synthetic */ EnumEntries f31669J;

    /* renamed from: e */
    public static final EnumC6044a f31670e;

    /* renamed from: f */
    public static final EnumC6044a f31671f;

    /* renamed from: g */
    public static final EnumC6044a f31672g;

    /* renamed from: h */
    public static final EnumC6044a f31673h;

    /* renamed from: i */
    public static final EnumC6044a f31674i;

    /* renamed from: j */
    public static final EnumC6044a f31675j;

    /* renamed from: k */
    public static final EnumC6044a f31676k;

    /* renamed from: l */
    public static final EnumC6044a f31677l;

    /* renamed from: m */
    public static final EnumC6044a f31678m;

    /* renamed from: n */
    public static final EnumC6044a f31679n;

    /* renamed from: o */
    public static final EnumC6044a f31680o;

    /* renamed from: p */
    public static final EnumC6044a f31681p;

    /* renamed from: q */
    public static final EnumC6044a f31682q;

    /* renamed from: r */
    public static final EnumC6044a f31683r;

    /* renamed from: s */
    public static final EnumC6044a f31684s;

    /* renamed from: t */
    public static final EnumC6044a f31685t;

    /* renamed from: u */
    public static final EnumC6044a f31686u;

    /* renamed from: v */
    public static final EnumC6044a f31687v;

    /* renamed from: w */
    public static final EnumC6044a f31688w;

    /* renamed from: x */
    public static final EnumC6044a f31689x;

    /* renamed from: y */
    public static final EnumC6044a f31690y;

    /* renamed from: z */
    public static final EnumC6044a f31691z;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSTypographyAttrs attrs;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        UDSTypographyHeadingStyle uDSTypographyHeadingStyle = UDSTypographyHeadingStyle.INSTANCE;
        UDSTypographyAttrs heading500 = uDSTypographyHeadingStyle.getHeading500();
        f31670e = new EnumC6044a("HEADING", 0, heading500.copy((49103 & 1) != 0 ? heading500.text : null, (49103 & 2) != 0 ? heading500.contentDescription : null, (49103 & 4) != 0 ? heading500.style : 0, (49103 & 8) != 0 ? heading500.color : 0, (49103 & 16) != 0 ? heading500.paddingTop : Integer.valueOf(C18515R.dimen.spacing__12x), (49103 & 32) != 0 ? heading500.maxLines : 3, (49103 & 64) != 0 ? heading500.icon : null, (49103 & 128) != 0 ? heading500.iconSize : null, (49103 & 256) != 0 ? heading500.listContentType : null, (49103 & 512) != 0 ? heading500.iconRightPadding : null, (49103 & 1024) != 0 ? heading500.lineHeight : null, (49103 & 2048) != 0 ? heading500.listPosition : null, (49103 & 4096) != 0 ? heading500.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading500.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading500.accessibilityHeading : true, (49103 & 32768) != 0 ? heading500.textSelectable : false));
        UDSTypographyAttrs heading600 = uDSTypographyHeadingStyle.getHeading600();
        f31671f = new EnumC6044a("HEADING_A11Y", 1, heading600.copy((49103 & 1) != 0 ? heading600.text : null, (49103 & 2) != 0 ? heading600.contentDescription : null, (49103 & 4) != 0 ? heading600.style : 0, (49103 & 8) != 0 ? heading600.color : 0, (49103 & 16) != 0 ? heading600.paddingTop : null, (49103 & 32) != 0 ? heading600.maxLines : null, (49103 & 64) != 0 ? heading600.icon : null, (49103 & 128) != 0 ? heading600.iconSize : null, (49103 & 256) != 0 ? heading600.listContentType : null, (49103 & 512) != 0 ? heading600.iconRightPadding : null, (49103 & 1024) != 0 ? heading600.lineHeight : null, (49103 & 2048) != 0 ? heading600.listPosition : null, (49103 & 4096) != 0 ? heading600.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading600.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading600.accessibilityHeading : true, (49103 & 32768) != 0 ? heading600.textSelectable : false));
        f31672g = new EnumC6044a(OneKeyLoyaltyFragment.DEFAULT, 2, uDSTypographyHeadingStyle.getHeading600());
        UDSTypographyAttrs heading400 = uDSTypographyHeadingStyle.getHeading400();
        Integer num = null;
        Integer num2 = null;
        f31673h = new EnumC6044a("SUBHEADING", 3, heading400.copy((49103 & 1) != 0 ? heading400.text : null, (49103 & 2) != 0 ? heading400.contentDescription : null, (49103 & 4) != 0 ? heading400.style : 0, (49103 & 8) != 0 ? heading400.color : 0, (49103 & 16) != 0 ? heading400.paddingTop : Integer.valueOf(C18515R.dimen.spacing__6x), (49103 & 32) != 0 ? heading400.maxLines : null, (49103 & 64) != 0 ? heading400.icon : null, (49103 & 128) != 0 ? heading400.iconSize : null, (49103 & 256) != 0 ? heading400.listContentType : null, (49103 & 512) != 0 ? heading400.iconRightPadding : null, (49103 & 1024) != 0 ? heading400.lineHeight : null, (49103 & 2048) != 0 ? heading400.listPosition : null, (49103 & 4096) != 0 ? heading400.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading400.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading400.accessibilityHeading : false, (49103 & 32768) != 0 ? heading400.textSelectable : false));
        f31674i = new EnumC6044a("HEADING300", 4, uDSTypographyHeadingStyle.getHeading300());
        f31675j = new EnumC6044a("HEADING400", 5, uDSTypographyHeadingStyle.getHeading400());
        f31676k = new EnumC6044a("HEADING500", 6, uDSTypographyHeadingStyle.getHeading500());
        f31677l = new EnumC6044a("HEADING600", 7, uDSTypographyHeadingStyle.getHeading600());
        UDSTypographyAttrs textTypography700 = uDSTypographyHeadingStyle.getTextTypography700();
        f31678m = new EnumC6044a("HEADING700", 8, textTypography700.copy((49103 & 1) != 0 ? textTypography700.text : null, (49103 & 2) != 0 ? textTypography700.contentDescription : null, (49103 & 4) != 0 ? textTypography700.style : 0, (49103 & 8) != 0 ? textTypography700.color : 0, (49103 & 16) != 0 ? textTypography700.paddingTop : Integer.valueOf(C18515R.dimen.spacing__3x), (49103 & 32) != 0 ? textTypography700.maxLines : null, (49103 & 64) != 0 ? textTypography700.icon : null, (49103 & 128) != 0 ? textTypography700.iconSize : null, (49103 & 256) != 0 ? textTypography700.listContentType : null, (49103 & 512) != 0 ? textTypography700.iconRightPadding : null, (49103 & 1024) != 0 ? textTypography700.lineHeight : null, (49103 & 2048) != 0 ? textTypography700.listPosition : null, (49103 & 4096) != 0 ? textTypography700.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? textTypography700.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textTypography700.accessibilityHeading : false, (49103 & 32768) != 0 ? textTypography700.textSelectable : false));
        f31679n = new EnumC6044a("HEADING800", 9, uDSTypographyHeadingStyle.getTextTypography800());
        UDSTypographyAttrs heading300 = uDSTypographyHeadingStyle.getHeading300();
        f31680o = new EnumC6044a("SUBSUBHEADING", 10, heading300.copy((49103 & 1) != 0 ? heading300.text : null, (49103 & 2) != 0 ? heading300.contentDescription : null, (49103 & 4) != 0 ? heading300.style : 0, (49103 & 8) != 0 ? heading300.color : 0, (49103 & 16) != 0 ? heading300.paddingTop : Integer.valueOf(C18515R.dimen.spacing__3x), (49103 & 32) != 0 ? heading300.maxLines : null, (49103 & 64) != 0 ? heading300.icon : null, (49103 & 128) != 0 ? heading300.iconSize : null, (49103 & 256) != 0 ? heading300.listContentType : null, (49103 & 512) != 0 ? heading300.iconRightPadding : null, (49103 & 1024) != 0 ? heading300.lineHeight : null, (49103 & 2048) != 0 ? heading300.listPosition : null, (49103 & 4096) != 0 ? heading300.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading300.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading300.accessibilityHeading : false, (49103 & 32768) != 0 ? heading300.textSelectable : false));
        UDSTypographyAttrs subheading = uDSTypographyHeadingStyle.getSubheading();
        f31681p = new EnumC6044a("SUBSUBHEADING_NORMAL", 11, subheading.copy((49103 & 1) != 0 ? subheading.text : null, (49103 & 2) != 0 ? subheading.contentDescription : null, (49103 & 4) != 0 ? subheading.style : 0, (49103 & 8) != 0 ? subheading.color : 0, (49103 & 16) != 0 ? subheading.paddingTop : Integer.valueOf(C18515R.dimen.spacing__3x), (49103 & 32) != 0 ? subheading.maxLines : null, (49103 & 64) != 0 ? subheading.icon : null, (49103 & 128) != 0 ? subheading.iconSize : null, (49103 & 256) != 0 ? subheading.listContentType : null, (49103 & 512) != 0 ? subheading.iconRightPadding : null, (49103 & 1024) != 0 ? subheading.lineHeight : null, (49103 & 2048) != 0 ? subheading.listPosition : null, (49103 & 4096) != 0 ? subheading.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? subheading.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? subheading.accessibilityHeading : false, (49103 & 32768) != 0 ? subheading.textSelectable : false));
        UDSTypographyAttrs textTypeScale200 = uDSTypographyHeadingStyle.getTextTypeScale200();
        f31682q = new EnumC6044a("SUBSUBText", 12, textTypeScale200.copy((49103 & 1) != 0 ? textTypeScale200.text : null, (49103 & 2) != 0 ? textTypeScale200.contentDescription : null, (49103 & 4) != 0 ? textTypeScale200.style : 0, (49103 & 8) != 0 ? textTypeScale200.color : C18515R.color.text_muted, (49103 & 16) != 0 ? textTypeScale200.paddingTop : Integer.valueOf(C18515R.dimen.spacing__1x), (49103 & 32) != 0 ? textTypeScale200.maxLines : null, (49103 & 64) != 0 ? textTypeScale200.icon : null, (49103 & 128) != 0 ? textTypeScale200.iconSize : null, (49103 & 256) != 0 ? textTypeScale200.listContentType : null, (49103 & 512) != 0 ? textTypeScale200.iconRightPadding : null, (49103 & 1024) != 0 ? textTypeScale200.lineHeight : null, (49103 & 2048) != 0 ? textTypeScale200.listPosition : null, (49103 & 4096) != 0 ? textTypeScale200.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? textTypeScale200.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textTypeScale200.accessibilityHeading : false, (49103 & 32768) != 0 ? textTypeScale200.textSelectable : false));
        UDSTypographyAttrs heading5002 = uDSTypographyHeadingStyle.getHeading500();
        f31683r = new EnumC6044a("DIALOG_HEADING", 13, heading5002.copy((49103 & 1) != 0 ? heading5002.text : null, (49103 & 2) != 0 ? heading5002.contentDescription : null, (49103 & 4) != 0 ? heading5002.style : 0, (49103 & 8) != 0 ? heading5002.color : 0, (49103 & 16) != 0 ? heading5002.paddingTop : Integer.valueOf(C18515R.dimen.spacing__6x), (49103 & 32) != 0 ? heading5002.maxLines : null, (49103 & 64) != 0 ? heading5002.icon : null, (49103 & 128) != 0 ? heading5002.iconSize : null, (49103 & 256) != 0 ? heading5002.listContentType : null, (49103 & 512) != 0 ? heading5002.iconRightPadding : null, (49103 & 1024) != 0 ? heading5002.lineHeight : null, (49103 & 2048) != 0 ? heading5002.listPosition : null, (49103 & 4096) != 0 ? heading5002.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading5002.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading5002.accessibilityHeading : false, (49103 & 32768) != 0 ? heading5002.textSelectable : false));
        int i14 = C18515R.style.TextTypographyParagraph2;
        int i15 = C18515R.color.dialog__body__text_color;
        Integer numValueOf = Integer.valueOf(C18515R.dimen.spacing__2x);
        ListContentType listContentType = ListContentType.ICON;
        Integer numValueOf2 = Integer.valueOf(C18515R.dimen.typography__paragraph_2__font_line_height);
        boolean z14 = false;
        boolean z15 = true;
        f31684s = new EnumC6044a("DIALOG_BODY", 14, new UDSTypographyAttrs(null, null, i14, i15, numValueOf, null, null, null, listContentType, null, numValueOf2, num, null, num2, z14, z15, 31459, null));
        Object[] objArr = null == true ? 1 : 0;
        Object[] objArr2 = null == true ? 1 : 0;
        Object[] objArr3 = null == true ? 1 : 0;
        Object[] objArr4 = null == true ? 1 : 0;
        f31685t = new EnumC6044a("DIALOG_BODY_LINK", 15, new UDSTypographyAttrs(objArr2, objArr3, C18515R.style.TextTypographyParagraph2, C18515R.color.link__default__text_color, Integer.valueOf(C18515R.dimen.spacing__2x), num, objArr4, num2, listContentType, null, Integer.valueOf(C18515R.dimen.typography__paragraph_2__font_line_height), objArr, null, null, false, true, 31459, null));
        int i16 = C18515R.style.TextTypographyParagraph2;
        int i17 = C18515R.color.dialog__body__text_color;
        int i18 = C18515R.dimen.spacing__3x;
        int i19 = C18515R.dimen.typography__paragraph_2__font_line_height;
        Object[] objArr5 = null == true ? 1 : 0;
        Object[] objArr6 = null == true ? 1 : 0;
        f31686u = new EnumC6044a("DIALOG_LOADING_TEXT", 16, new UDSTypographyAttrs(null, objArr5, i16, i17, Integer.valueOf(i18), null, null, objArr6, null, null, Integer.valueOf(i19), null, null, 1, false, false, 56291, null));
        UDSTypographyParagraphStyle uDSTypographyParagraphStyle = UDSTypographyParagraphStyle.INSTANCE;
        UDSTypographyAttrs paragraphFirstElement300 = uDSTypographyParagraphStyle.getParagraphFirstElement300();
        f31687v = new EnumC6044a("PARAGRAPH_FIRST_ELEMENT", 17, paragraphFirstElement300.copy((49103 & 1) != 0 ? paragraphFirstElement300.text : null, (49103 & 2) != 0 ? paragraphFirstElement300.contentDescription : null, (49103 & 4) != 0 ? paragraphFirstElement300.style : 0, (49103 & 8) != 0 ? paragraphFirstElement300.color : 0, (49103 & 16) != 0 ? paragraphFirstElement300.paddingTop : null, (49103 & 32) != 0 ? paragraphFirstElement300.maxLines : null, (49103 & 64) != 0 ? paragraphFirstElement300.icon : null, (49103 & 128) != 0 ? paragraphFirstElement300.iconSize : null, (49103 & 256) != 0 ? paragraphFirstElement300.listContentType : listContentType, (49103 & 512) != 0 ? paragraphFirstElement300.iconRightPadding : null, (49103 & 1024) != 0 ? paragraphFirstElement300.lineHeight : null, (49103 & 2048) != 0 ? paragraphFirstElement300.listPosition : null, (49103 & 4096) != 0 ? paragraphFirstElement300.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? paragraphFirstElement300.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? paragraphFirstElement300.accessibilityHeading : false, (49103 & 32768) != 0 ? paragraphFirstElement300.textSelectable : true));
        UDSTypographyAttrs paragraph300 = uDSTypographyParagraphStyle.getParagraph300();
        f31688w = new EnumC6044a("PARAGRAPH", 18, paragraph300.copy((49103 & 1) != 0 ? paragraph300.text : null, (49103 & 2) != 0 ? paragraph300.contentDescription : null, (49103 & 4) != 0 ? paragraph300.style : 0, (49103 & 8) != 0 ? paragraph300.color : 0, (49103 & 16) != 0 ? paragraph300.paddingTop : Integer.valueOf(C18515R.dimen.spacing__2x), (49103 & 32) != 0 ? paragraph300.maxLines : null, (49103 & 64) != 0 ? paragraph300.icon : null, (49103 & 128) != 0 ? paragraph300.iconSize : null, (49103 & 256) != 0 ? paragraph300.listContentType : listContentType, (49103 & 512) != 0 ? paragraph300.iconRightPadding : null, (49103 & 1024) != 0 ? paragraph300.lineHeight : null, (49103 & 2048) != 0 ? paragraph300.listPosition : null, (49103 & 4096) != 0 ? paragraph300.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? paragraph300.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? paragraph300.accessibilityHeading : false, (49103 & 32768) != 0 ? paragraph300.textSelectable : true));
        UDSTypographyAttrs paragraph200 = uDSTypographyParagraphStyle.getParagraph200();
        f31689x = new EnumC6044a("ERROR", 19, paragraph200.copy((49103 & 1) != 0 ? paragraph200.text : null, (49103 & 2) != 0 ? paragraph200.contentDescription : null, (49103 & 4) != 0 ? paragraph200.style : 0, (49103 & 8) != 0 ? paragraph200.color : C18515R.color.accent__5, (49103 & 16) != 0 ? paragraph200.paddingTop : null, (49103 & 32) != 0 ? paragraph200.maxLines : null, (49103 & 64) != 0 ? paragraph200.icon : null, (49103 & 128) != 0 ? paragraph200.iconSize : null, (49103 & 256) != 0 ? paragraph200.listContentType : null, (49103 & 512) != 0 ? paragraph200.iconRightPadding : null, (49103 & 1024) != 0 ? paragraph200.lineHeight : null, (49103 & 2048) != 0 ? paragraph200.listPosition : null, (49103 & 4096) != 0 ? paragraph200.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? paragraph200.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? paragraph200.accessibilityHeading : false, (49103 & 32768) != 0 ? paragraph200.textSelectable : false));
        UDSTypographyAttrs paragraph3002 = uDSTypographyParagraphStyle.getParagraph300();
        f31690y = new EnumC6044a("PARAGRAPH_LINK", 20, paragraph3002.copy((49103 & 1) != 0 ? paragraph3002.text : null, (49103 & 2) != 0 ? paragraph3002.contentDescription : null, (49103 & 4) != 0 ? paragraph3002.style : C18515R.style.TextLinkBody01, (49103 & 8) != 0 ? paragraph3002.color : C18515R.color.link__default__text_color, (49103 & 16) != 0 ? paragraph3002.paddingTop : Integer.valueOf(C18515R.dimen.spacing__2x), (49103 & 32) != 0 ? paragraph3002.maxLines : null, (49103 & 64) != 0 ? paragraph3002.icon : null, (49103 & 128) != 0 ? paragraph3002.iconSize : null, (49103 & 256) != 0 ? paragraph3002.listContentType : listContentType, (49103 & 512) != 0 ? paragraph3002.iconRightPadding : null, (49103 & 1024) != 0 ? paragraph3002.lineHeight : null, (49103 & 2048) != 0 ? paragraph3002.listPosition : null, (49103 & 4096) != 0 ? paragraph3002.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? paragraph3002.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? paragraph3002.accessibilityHeading : false, (49103 & 32768) != 0 ? paragraph3002.textSelectable : false));
        UDSTypographyListItemStyle uDSTypographyListItemStyle = UDSTypographyListItemStyle.INSTANCE;
        UDSTypographyAttrs list300Numbers = uDSTypographyListItemStyle.getList300Numbers();
        f31691z = new EnumC6044a("ORDERED_LIST", 21, list300Numbers.copy((49103 & 1) != 0 ? list300Numbers.text : null, (49103 & 2) != 0 ? list300Numbers.contentDescription : null, (49103 & 4) != 0 ? list300Numbers.style : 0, (49103 & 8) != 0 ? list300Numbers.color : 0, (49103 & 16) != 0 ? list300Numbers.paddingTop : null, (49103 & 32) != 0 ? list300Numbers.maxLines : null, (49103 & 64) != 0 ? list300Numbers.icon : null, (49103 & 128) != 0 ? list300Numbers.iconSize : null, (49103 & 256) != 0 ? list300Numbers.listContentType : null, (49103 & 512) != 0 ? list300Numbers.iconRightPadding : null, (49103 & 1024) != 0 ? list300Numbers.lineHeight : null, (49103 & 2048) != 0 ? list300Numbers.listPosition : null, (49103 & 4096) != 0 ? list300Numbers.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list300Numbers.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list300Numbers.accessibilityHeading : false, (49103 & 32768) != 0 ? list300Numbers.textSelectable : true));
        UDSTypographyAttrs list300Numbers2 = uDSTypographyListItemStyle.getList300Numbers();
        f31660A = new EnumC6044a("ORDERED_LIST_LINK", 22, list300Numbers2.copy((49103 & 1) != 0 ? list300Numbers2.text : null, (49103 & 2) != 0 ? list300Numbers2.contentDescription : null, (49103 & 4) != 0 ? list300Numbers2.style : C18515R.style.TextLinkBody01, (49103 & 8) != 0 ? list300Numbers2.color : C18515R.color.link__default__text_color, (49103 & 16) != 0 ? list300Numbers2.paddingTop : Integer.valueOf(C18515R.dimen.spacing__zero), (49103 & 32) != 0 ? list300Numbers2.maxLines : null, (49103 & 64) != 0 ? list300Numbers2.icon : null, (49103 & 128) != 0 ? list300Numbers2.iconSize : null, (49103 & 256) != 0 ? list300Numbers2.listContentType : null, (49103 & 512) != 0 ? list300Numbers2.iconRightPadding : null, (49103 & 1024) != 0 ? list300Numbers2.lineHeight : null, (49103 & 2048) != 0 ? list300Numbers2.listPosition : null, (49103 & 4096) != 0 ? list300Numbers2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list300Numbers2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list300Numbers2.accessibilityHeading : false, (49103 & 32768) != 0 ? list300Numbers2.textSelectable : false));
        UDSTypographyAttrs list300Bullets = uDSTypographyListItemStyle.getList300Bullets();
        f31661B = new EnumC6044a("BULLETS", 23, list300Bullets.copy((49103 & 1) != 0 ? list300Bullets.text : null, (49103 & 2) != 0 ? list300Bullets.contentDescription : null, (49103 & 4) != 0 ? list300Bullets.style : 0, (49103 & 8) != 0 ? list300Bullets.color : 0, (49103 & 16) != 0 ? list300Bullets.paddingTop : null, (49103 & 32) != 0 ? list300Bullets.maxLines : null, (49103 & 64) != 0 ? list300Bullets.icon : null, (49103 & 128) != 0 ? list300Bullets.iconSize : null, (49103 & 256) != 0 ? list300Bullets.listContentType : null, (49103 & 512) != 0 ? list300Bullets.iconRightPadding : null, (49103 & 1024) != 0 ? list300Bullets.lineHeight : null, (49103 & 2048) != 0 ? list300Bullets.listPosition : null, (49103 & 4096) != 0 ? list300Bullets.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list300Bullets.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list300Bullets.accessibilityHeading : false, (49103 & 32768) != 0 ? list300Bullets.textSelectable : true));
        UDSTypographyAttrs list300Bullets2 = uDSTypographyListItemStyle.getList300Bullets();
        f31662C = new EnumC6044a("BULLETS_LINK", 24, list300Bullets2.copy((49103 & 1) != 0 ? list300Bullets2.text : null, (49103 & 2) != 0 ? list300Bullets2.contentDescription : null, (49103 & 4) != 0 ? list300Bullets2.style : C18515R.style.TextLinkBody01, (49103 & 8) != 0 ? list300Bullets2.color : C18515R.color.link__default__text_color, (49103 & 16) != 0 ? list300Bullets2.paddingTop : Integer.valueOf(C18515R.dimen.spacing__zero), (49103 & 32) != 0 ? list300Bullets2.maxLines : null, (49103 & 64) != 0 ? list300Bullets2.icon : null, (49103 & 128) != 0 ? list300Bullets2.iconSize : null, (49103 & 256) != 0 ? list300Bullets2.listContentType : null, (49103 & 512) != 0 ? list300Bullets2.iconRightPadding : null, (49103 & 1024) != 0 ? list300Bullets2.lineHeight : null, (49103 & 2048) != 0 ? list300Bullets2.listPosition : null, (49103 & 4096) != 0 ? list300Bullets2.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list300Bullets2.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list300Bullets2.accessibilityHeading : false, (49103 & 32768) != 0 ? list300Bullets2.textSelectable : false));
        UDSTypographyAttrs list300 = uDSTypographyListItemStyle.getList300();
        f31663D = new EnumC6044a("UNORDERED_LIST", 25, list300.copy((49103 & 1) != 0 ? list300.text : null, (49103 & 2) != 0 ? list300.contentDescription : null, (49103 & 4) != 0 ? list300.style : 0, (49103 & 8) != 0 ? list300.color : 0, (49103 & 16) != 0 ? list300.paddingTop : null, (49103 & 32) != 0 ? list300.maxLines : null, (49103 & 64) != 0 ? list300.icon : null, (49103 & 128) != 0 ? list300.iconSize : null, (49103 & 256) != 0 ? list300.listContentType : null, (49103 & 512) != 0 ? list300.iconRightPadding : null, (49103 & 1024) != 0 ? list300.lineHeight : null, (49103 & 2048) != 0 ? list300.listPosition : null, (49103 & 4096) != 0 ? list300.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list300.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list300.accessibilityHeading : false, (49103 & 32768) != 0 ? list300.textSelectable : true));
        UDSTypographyAttrs list3002 = uDSTypographyListItemStyle.getList300();
        f31664E = new EnumC6044a("UNORDERED_LIST_LINK", 26, list3002.copy((49103 & 1) != 0 ? list3002.text : null, (49103 & 2) != 0 ? list3002.contentDescription : null, (49103 & 4) != 0 ? list3002.style : C18515R.style.TextLinkBody01, (49103 & 8) != 0 ? list3002.color : C18515R.color.link__default__text_color, (49103 & 16) != 0 ? list3002.paddingTop : Integer.valueOf(C18515R.dimen.spacing__zero), (49103 & 32) != 0 ? list3002.maxLines : null, (49103 & 64) != 0 ? list3002.icon : null, (49103 & 128) != 0 ? list3002.iconSize : null, (49103 & 256) != 0 ? list3002.listContentType : null, (49103 & 512) != 0 ? list3002.iconRightPadding : null, (49103 & 1024) != 0 ? list3002.lineHeight : null, (49103 & 2048) != 0 ? list3002.listPosition : null, (49103 & 4096) != 0 ? list3002.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list3002.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list3002.accessibilityHeading : false, (49103 & 32768) != 0 ? list3002.textSelectable : false));
        UDSTypographyAttrs heading800 = uDSTypographyHeadingStyle.getHeading800();
        Integer num3 = null;
        f31665F = new EnumC6044a("FULLSCREEN_DIALOG_TITLE", 27, heading800.copy((49103 & 1) != 0 ? heading800.text : null, (49103 & 2) != 0 ? heading800.contentDescription : null, (49103 & 4) != 0 ? heading800.style : 0, (49103 & 8) != 0 ? heading800.color : 0, (49103 & 16) != 0 ? heading800.paddingTop : Integer.valueOf(C18515R.dimen.spacing__6x), (49103 & 32) != 0 ? heading800.maxLines : null, (49103 & 64) != 0 ? heading800.icon : null, (49103 & 128) != 0 ? heading800.iconSize : null, (49103 & 256) != 0 ? heading800.listContentType : null, (49103 & 512) != 0 ? heading800.iconRightPadding : null, (49103 & 1024) != 0 ? heading800.lineHeight : null, (49103 & 2048) != 0 ? heading800.listPosition : null, (49103 & 4096) != 0 ? heading800.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading800.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading800.accessibilityHeading : false, (49103 & 32768) != 0 ? heading800.textSelectable : false));
        UDSTypographyAttrs heading6002 = uDSTypographyHeadingStyle.getHeading600();
        f31666G = new EnumC6044a("TOOLBAR_TITLE", 28, heading6002.copy((49103 & 1) != 0 ? heading6002.text : null, (49103 & 2) != 0 ? heading6002.contentDescription : null, (49103 & 4) != 0 ? heading6002.style : 0, (49103 & 8) != 0 ? heading6002.color : 0, (49103 & 16) != 0 ? heading6002.paddingTop : null, (49103 & 32) != 0 ? heading6002.maxLines : null, (49103 & 64) != 0 ? heading6002.icon : null, (49103 & 128) != 0 ? heading6002.iconSize : null, (49103 & 256) != 0 ? heading6002.listContentType : null, (49103 & 512) != 0 ? heading6002.iconRightPadding : null, (49103 & 1024) != 0 ? heading6002.lineHeight : null, (49103 & 2048) != 0 ? heading6002.listPosition : null, (49103 & 4096) != 0 ? heading6002.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading6002.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading6002.accessibilityHeading : true, (49103 & 32768) != 0 ? heading6002.textSelectable : false));
        int i24 = C18515R.style.TextTypographySubheading;
        int i25 = C18515R.dimen.spacing__1x;
        int i26 = C18515R.dimen.typography__paragraph_2__font_line_height;
        int i27 = C18515R.color.typography__subheading__text_color;
        Integer numValueOf3 = Integer.valueOf(i25);
        CharSequence charSequence = null;
        CharSequence charSequence2 = null;
        boolean z16 = false;
        f31667H = new EnumC6044a("TOP_NAV_SUBHEADING", 29, new UDSTypographyAttrs(charSequence, charSequence2, i24, i27, numValueOf3, num3, null, null, null, null, Integer.valueOf(i26), null, null, null, z16, false, 64483, null));
        EnumC6044a[] enumC6044aArrM26863a = m26863a();
        f31668I = enumC6044aArrM26863a;
        f31669J = EnumEntriesKt.m123683a(enumC6044aArrM26863a);
    }

    public EnumC6044a(String str, int i14, UDSTypographyAttrs uDSTypographyAttrs) {
        this.attrs = uDSTypographyAttrs;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6044a[] m26863a() {
        return new EnumC6044a[]{f31670e, f31671f, f31672g, f31673h, f31674i, f31675j, f31676k, f31677l, f31678m, f31679n, f31680o, f31681p, f31682q, f31683r, f31684s, f31685t, f31686u, f31687v, f31688w, f31689x, f31690y, f31691z, f31660A, f31661B, f31662C, f31663D, f31664E, f31665F, f31666G, f31667H};
    }

    public static EnumC6044a valueOf(String str) {
        return (EnumC6044a) Enum.valueOf(EnumC6044a.class, str);
    }

    public static EnumC6044a[] values() {
        return (EnumC6044a[]) f31668I.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UDSTypographyAttrs getAttrs() {
        return this.attrs;
    }
}
