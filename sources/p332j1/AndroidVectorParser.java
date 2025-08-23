package p332j1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import p034b3.C5935d;
import p034b3.C5942k;
import p306i1.C33476g;

/* compiled from: XmlVectorParser.android.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0018\u00010\nR\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J%\u0010(\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u001a¢\u0006\u0004\b(\u0010\"J?\u0010*\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0018\u00010\nR\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J7\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0013\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0018\u00010\nR\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00104\u001a\u00020\u001d2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010:\u001a\u0004\b;\u0010<R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010=\u001a\u0004\b>\u00102\"\u0004\b?\u00109R\u0014\u0010B\u001a\u00020@8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b#\u0010A¨\u0006C"}, m122960d2 = {"Lj1/a;", "", "Lorg/xmlpull/v1/XmlPullParser;", "xmlParser", "", "config", "<init>", "(Lorg/xmlpull/v1/XmlPullParser;I)V", "Landroid/content/res/Resources;", "res", "Landroid/content/res/Resources$Theme;", "theme", "Landroid/util/AttributeSet;", "set", "", "attrs", "Landroid/content/res/TypedArray;", "k", "(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;", "typedArray", "", "attrName", "resId", "defaultValue", "h", "(Landroid/content/res/TypedArray;Ljava/lang/String;II)I", "", "g", "(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F", "", "d", "(Landroid/content/res/TypedArray;Ljava/lang/String;IZ)Z", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(Landroid/content/res/TypedArray;IF)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/res/TypedArray;II)I", "i", "(Landroid/content/res/TypedArray;I)Ljava/lang/String;", "defValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lb3/d;", PhoneLaunchActivity.TAG, "(Landroid/content/res/TypedArray;Landroid/content/res/Resources$Theme;Ljava/lang/String;II)Lb3/d;", "Landroid/content/res/ColorStateList;", "e", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)Landroid/content/res/ColorStateList;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "resConfig", "", "l", "(I)V", "Lorg/xmlpull/v1/XmlPullParser;", "j", "()Lorg/xmlpull/v1/XmlPullParser;", "I", "getConfig", "setConfig", "Li1/g;", "Li1/g;", "pathParser", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j1.a, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class AndroidVectorParser {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final XmlPullParser xmlParser;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int config;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final C33476g pathParser;

    public AndroidVectorParser(@NotNull XmlPullParser xmlPullParser, int i14) {
        this.xmlParser = xmlPullParser;
        this.config = i14;
        this.pathParser = new C33476g();
    }

    /* renamed from: a */
    public final float m107346a(@NotNull TypedArray typedArray, int index, float defValue) {
        float dimension = typedArray.getDimension(index, defValue);
        m107357l(typedArray.getChangingConfigurations());
        return dimension;
    }

    /* renamed from: b */
    public final float m107347b(@NotNull TypedArray typedArray, int index, float defaultValue) {
        float f14 = typedArray.getFloat(index, defaultValue);
        m107357l(typedArray.getChangingConfigurations());
        return f14;
    }

    /* renamed from: c */
    public final int m107348c(@NotNull TypedArray typedArray, int index, int defaultValue) {
        int i14 = typedArray.getInt(index, defaultValue);
        m107357l(typedArray.getChangingConfigurations());
        return i14;
    }

    /* renamed from: d */
    public final boolean m107349d(@NotNull TypedArray typedArray, @NotNull String attrName, int resId, boolean defaultValue) {
        boolean zM26648e = C5942k.m26648e(typedArray, this.xmlParser, attrName, resId, defaultValue);
        m107357l(typedArray.getChangingConfigurations());
        return zM26648e;
    }

    /* renamed from: e */
    public final ColorStateList m107350e(@NotNull TypedArray typedArray, Resources.Theme theme, @NotNull String attrName, int resId) {
        ColorStateList colorStateListM26650g = C5942k.m26650g(typedArray, this.xmlParser, theme, attrName, resId);
        m107357l(typedArray.getChangingConfigurations());
        return colorStateListM26650g;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidVectorParser)) {
            return false;
        }
        AndroidVectorParser androidVectorParser = (AndroidVectorParser) other;
        return Intrinsics.m123810e(this.xmlParser, androidVectorParser.xmlParser) && this.config == androidVectorParser.config;
    }

    @NotNull
    /* renamed from: f */
    public final C5935d m107351f(@NotNull TypedArray typedArray, Resources.Theme theme, @NotNull String attrName, int resId, int defaultValue) {
        C5935d c5935dM26652i = C5942k.m26652i(typedArray, this.xmlParser, theme, attrName, resId, defaultValue);
        m107357l(typedArray.getChangingConfigurations());
        return c5935dM26652i;
    }

    /* renamed from: g */
    public final float m107352g(@NotNull TypedArray typedArray, @NotNull String attrName, int resId, float defaultValue) {
        float fM26653j = C5942k.m26653j(typedArray, this.xmlParser, attrName, resId, defaultValue);
        m107357l(typedArray.getChangingConfigurations());
        return fM26653j;
    }

    /* renamed from: h */
    public final int m107353h(@NotNull TypedArray typedArray, @NotNull String attrName, int resId, int defaultValue) {
        int iM26654k = C5942k.m26654k(typedArray, this.xmlParser, attrName, resId, defaultValue);
        m107357l(typedArray.getChangingConfigurations());
        return iM26654k;
    }

    public int hashCode() {
        return (this.xmlParser.hashCode() * 31) + Integer.hashCode(this.config);
    }

    /* renamed from: i */
    public final String m107354i(@NotNull TypedArray typedArray, int index) {
        String string = typedArray.getString(index);
        m107357l(typedArray.getChangingConfigurations());
        return string;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final XmlPullParser getXmlParser() {
        return this.xmlParser;
    }

    @NotNull
    /* renamed from: k */
    public final TypedArray m107356k(@NotNull Resources res, Resources.Theme theme, @NotNull AttributeSet set, @NotNull int[] attrs) {
        TypedArray typedArrayM26660q = C5942k.m26660q(res, theme, set, attrs);
        m107357l(typedArrayM26660q.getChangingConfigurations());
        return typedArrayM26660q;
    }

    /* renamed from: l */
    public final void m107357l(int resConfig) {
        this.config = resConfig | this.config;
    }

    @NotNull
    public String toString() {
        return "AndroidVectorParser(xmlParser=" + this.xmlParser + ", config=" + this.config + ')';
    }

    public /* synthetic */ AndroidVectorParser(XmlPullParser xmlPullParser, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(xmlPullParser, (i15 & 2) != 0 ? 0 : i14);
    }
}
