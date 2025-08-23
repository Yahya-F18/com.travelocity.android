package kotlin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.C4603R;
import androidx.navigation.common.C4604R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.C33725d0;
import kotlin.C33740l;
import kotlin.C33749r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: NavInflater.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 $2\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J7\u0010$\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'¨\u0006("}, m122960d2 = {"Li7/c0;", "", "Landroid/content/Context;", "context", "Li7/k0;", "navigatorProvider", "<init>", "(Landroid/content/Context;Li7/k0;)V", "", "graphResId", "Li7/x;", "b", "(I)Li7/x;", "Landroid/content/res/Resources;", "res", "Landroid/content/res/XmlResourceParser;", "parser", "Landroid/util/AttributeSet;", "attrs", "Li7/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Li7/u;", "dest", "", PhoneLaunchActivity.TAG, "(Landroid/content/res/Resources;Li7/u;Landroid/util/AttributeSet;I)V", "Landroid/os/Bundle;", "bundle", "e", "(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "Li7/l;", "d", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Li7/l;", "g", "(Landroid/content/res/Resources;Li7/u;Landroid/util/AttributeSet;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/res/Resources;Li7/u;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V", "Landroid/content/Context;", "Li7/k0;", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.c0 */
/* loaded from: classes12.dex */
public final class C33723c0 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final ThreadLocal<TypedValue> f127344d = new ThreadLocal<>();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C33739k0 navigatorProvider;

    /* compiled from: NavInflater.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Li7/c0$a;", "", "<init>", "()V", "Landroid/util/TypedValue;", "value", "Li7/g0;", "navType", "expectedNavType", "", "argType", "foundType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/util/TypedValue;Li7/g0;Li7/g0;Ljava/lang/String;Ljava/lang/String;)Li7/g0;", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/String;", "TAG_ACTION", "TAG_ARGUMENT", "TAG_DEEP_LINK", "TAG_INCLUDE", "Ljava/lang/ThreadLocal;", "sTmpValue", "Ljava/lang/ThreadLocal;", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.c0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC33731g0<?> m100052a(@NotNull TypedValue value, AbstractC33731g0<?> navType, @NotNull AbstractC33731g0<?> expectedNavType, String argType, @NotNull String foundType) throws XmlPullParserException {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(expectedNavType, "expectedNavType");
            Intrinsics.checkNotNullParameter(foundType, "foundType");
            if (navType == null || navType == expectedNavType) {
                return navType == null ? expectedNavType : navType;
            }
            throw new XmlPullParserException("Type is " + argType + " but found " + foundType + ": " + value.data);
        }

        public Companion() {
        }
    }

    public C33723c0(@NotNull Context context, @NotNull C33739k0 navigatorProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
    }

    /* renamed from: a */
    public final C33752u m100045a(Resources res, XmlResourceParser parser, AttributeSet attrs, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        C33739k0 c33739k0 = this.navigatorProvider;
        String name = parser.getName();
        Intrinsics.checkNotNullExpressionValue(name, "parser.name");
        C33752u c33752uMo100024a = c33739k0.mo100178e(name).mo100024a();
        c33752uMo100024a.mo100029C(this.context, attrs);
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = parser.getName();
                if (Intrinsics.m123810e("argument", name2)) {
                    this.m100050f(res, c33752uMo100024a, attrs, graphResId);
                } else if (Intrinsics.m123810e("deepLink", name2)) {
                    this.m100051g(res, c33752uMo100024a, attrs);
                } else if (Intrinsics.m123810e("action", name2)) {
                    this.m100047c(res, c33752uMo100024a, attrs, parser, graphResId);
                } else {
                    C33723c0 c33723c0 = this;
                    Resources resources = res;
                    XmlResourceParser xmlResourceParser = parser;
                    AttributeSet attributeSet = attrs;
                    int i14 = graphResId;
                    if (Intrinsics.m123810e("include", name2) && (c33752uMo100024a instanceof C33755x)) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C4603R.styleable.NavInclude);
                        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                        ((C33755x) c33752uMo100024a).m100408K(c33723c0.m100046b(typedArrayObtainAttributes.getResourceId(C4603R.styleable.NavInclude_graph, 0)));
                        Unit unit = Unit.f159932a;
                        typedArrayObtainAttributes.recycle();
                    } else if (c33752uMo100024a instanceof C33755x) {
                        ((C33755x) c33752uMo100024a).m100408K(c33723c0.m100045a(resources, xmlResourceParser, attributeSet, i14));
                    }
                    this = c33723c0;
                    res = resources;
                    attrs = attributeSet;
                    parser = xmlResourceParser;
                    graphResId = i14;
                }
            }
        }
        return c33752uMo100024a;
    }

    @SuppressLint({"ResourceType"})
    @NotNull
    /* renamed from: b */
    public final C33755x m100046b(int graphResId) {
        int next;
        Resources res = this.context.getResources();
        XmlResourceParser xml = res.getXml(graphResId);
        Intrinsics.checkNotNullExpressionValue(xml, "res.getXml(graphResId)");
        AttributeSet attrs = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e14) {
                    throw new RuntimeException("Exception inflating " + res.getResourceName(graphResId) + " line " + xml.getLineNumber(), e14);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Intrinsics.checkNotNullExpressionValue(res, "res");
        Intrinsics.checkNotNullExpressionValue(attrs, "attrs");
        C33752u c33752uM100045a = m100045a(res, xml, attrs, graphResId);
        if (c33752uM100045a instanceof C33755x) {
            return (C33755x) c33752uM100045a;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }

    /* renamed from: c */
    public final void m100047c(Resources res, C33752u dest, AttributeSet attrs, XmlResourceParser parser, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        Context context = this.context;
        int[] NavAction = C4604R.styleable.NavAction;
        Intrinsics.checkNotNullExpressionValue(NavAction, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, NavAction, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4604R.styleable.NavAction_android_id, 0);
        C33732h c33732h = new C33732h(typedArrayObtainStyledAttributes.getResourceId(C4604R.styleable.NavAction_destination, 0), null, null, 6, null);
        C33725d0.a aVar = new C33725d0.a();
        aVar.m100075d(typedArrayObtainStyledAttributes.getBoolean(C4604R.styleable.NavAction_launchSingleTop, false));
        aVar.m100080k(typedArrayObtainStyledAttributes.getBoolean(C4604R.styleable.NavAction_restoreState, false));
        aVar.m100078g(typedArrayObtainStyledAttributes.getResourceId(C4604R.styleable.NavAction_popUpTo, -1), typedArrayObtainStyledAttributes.getBoolean(C4604R.styleable.NavAction_popUpToInclusive, false), typedArrayObtainStyledAttributes.getBoolean(C4604R.styleable.NavAction_popUpToSaveState, false));
        aVar.m100073b(typedArrayObtainStyledAttributes.getResourceId(C4604R.styleable.NavAction_enterAnim, -1));
        aVar.m100074c(typedArrayObtainStyledAttributes.getResourceId(C4604R.styleable.NavAction_exitAnim, -1));
        aVar.m100076e(typedArrayObtainStyledAttributes.getResourceId(C4604R.styleable.NavAction_popEnterAnim, -1));
        aVar.m100077f(typedArrayObtainStyledAttributes.getResourceId(C4604R.styleable.NavAction_popExitAnim, -1));
        c33732h.m100151e(aVar.m100072a());
        Bundle bundle = new Bundle();
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && Intrinsics.m123810e("argument", parser.getName())) {
                m100049e(res, bundle, attrs, graphResId);
            }
        }
        if (!bundle.isEmpty()) {
            c33732h.m100150d(bundle);
        }
        dest.m100382D(resourceId, c33732h);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public final C33740l m100048d(TypedArray a14, Resources res, int graphResId) throws XmlPullParserException {
        C33740l.a aVar = new C33740l.a();
        int i14 = 0;
        aVar.m100189c(a14.getBoolean(C4604R.styleable.NavArgument_nullable, false));
        ThreadLocal<TypedValue> threadLocal = f127344d;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = a14.getString(C4604R.styleable.NavArgument_argType);
        Object objMo100137h = null;
        AbstractC33731g0<Object> abstractC33731g0M100134a = string != null ? AbstractC33731g0.INSTANCE.m100134a(string, res.getResourcePackageName(graphResId)) : null;
        if (a14.getValue(C4604R.styleable.NavArgument_android_defaultValue, typedValue2)) {
            AbstractC33731g0<Object> abstractC33731g0 = AbstractC33731g0.f127383e;
            if (abstractC33731g0M100134a == abstractC33731g0) {
                int i15 = typedValue2.resourceId;
                if (i15 != 0) {
                    i14 = i15;
                } else if (typedValue2.type != 16 || typedValue2.data != 0) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + abstractC33731g0M100134a.getName() + ". Must be a reference to a resource.");
                }
                objMo100137h = Integer.valueOf(i14);
            } else {
                int i16 = typedValue2.resourceId;
                if (i16 != 0) {
                    if (abstractC33731g0M100134a != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + abstractC33731g0M100134a.getName() + ". You must use a \"" + abstractC33731g0.getName() + "\" type to reference other resources.");
                    }
                    objMo100137h = Integer.valueOf(i16);
                    abstractC33731g0M100134a = abstractC33731g0;
                } else if (abstractC33731g0M100134a == AbstractC33731g0.f127391m) {
                    objMo100137h = a14.getString(C4604R.styleable.NavArgument_android_defaultValue);
                } else {
                    int i17 = typedValue2.type;
                    if (i17 == 3) {
                        String string2 = typedValue2.string.toString();
                        if (abstractC33731g0M100134a == null) {
                            abstractC33731g0M100134a = AbstractC33731g0.INSTANCE.m100135b(string2);
                        }
                        objMo100137h = abstractC33731g0M100134a.mo100137h(string2);
                    } else if (i17 == 4) {
                        abstractC33731g0M100134a = INSTANCE.m100052a(typedValue2, abstractC33731g0M100134a, AbstractC33731g0.f127387i, string, "float");
                        objMo100137h = Float.valueOf(typedValue2.getFloat());
                    } else if (i17 == 5) {
                        abstractC33731g0M100134a = INSTANCE.m100052a(typedValue2, abstractC33731g0M100134a, AbstractC33731g0.f127382d, string, "dimension");
                        objMo100137h = Integer.valueOf((int) typedValue2.getDimension(res.getDisplayMetrics()));
                    } else if (i17 == 18) {
                        abstractC33731g0M100134a = INSTANCE.m100052a(typedValue2, abstractC33731g0M100134a, AbstractC33731g0.f127389k, string, "boolean");
                        objMo100137h = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i17 < 16 || i17 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        AbstractC33731g0<Object> abstractC33731g02 = AbstractC33731g0.f127387i;
                        if (abstractC33731g0M100134a == abstractC33731g02) {
                            abstractC33731g0M100134a = INSTANCE.m100052a(typedValue2, abstractC33731g0M100134a, abstractC33731g02, string, "float");
                            objMo100137h = Float.valueOf(typedValue2.data);
                        } else {
                            abstractC33731g0M100134a = INSTANCE.m100052a(typedValue2, abstractC33731g0M100134a, AbstractC33731g0.f127382d, string, "integer");
                            objMo100137h = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
        }
        if (objMo100137h != null) {
            aVar.m100188b(objMo100137h);
        }
        if (abstractC33731g0M100134a != null) {
            aVar.m100190d(abstractC33731g0M100134a);
        }
        return aVar.m100187a();
    }

    /* renamed from: e */
    public final void m100049e(Resources res, Bundle bundle, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, C4604R.styleable.NavArgument);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(C4604R.styleable.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        Intrinsics.checkNotNullExpressionValue(string, "array.getString(R.stylea…uments must have a name\")");
        C33740l c33740lM100048d = m100048d(typedArrayObtainAttributes, res, graphResId);
        if (c33740lM100048d.getIsDefaultValuePresent()) {
            c33740lM100048d.m100185d(string, bundle);
        }
        Unit unit = Unit.f159932a;
        typedArrayObtainAttributes.recycle();
    }

    /* renamed from: f */
    public final void m100050f(Resources res, C33752u dest, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, C4604R.styleable.NavArgument);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(C4604R.styleable.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        Intrinsics.checkNotNullExpressionValue(string, "array.getString(R.stylea…uments must have a name\")");
        dest.m100387b(string, m100048d(typedArrayObtainAttributes, res, graphResId));
        Unit unit = Unit.f159932a;
        typedArrayObtainAttributes.recycle();
    }

    /* renamed from: g */
    public final void m100051g(Resources res, C33752u dest, AttributeSet attrs) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, C4604R.styleable.NavDeepLink);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
        String string = typedArrayObtainAttributes.getString(C4604R.styleable.NavDeepLink_uri);
        String string2 = typedArrayObtainAttributes.getString(C4604R.styleable.NavDeepLink_action);
        String string3 = typedArrayObtainAttributes.getString(C4604R.styleable.NavDeepLink_mimeType);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        C33749r.a aVar = new C33749r.a();
        if (string != null) {
            String packageName = this.context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            aVar.m100345d(C41405k.m130407J(string, "${applicationId}", packageName, false, 4, null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "context.packageName");
            aVar.m100343b(C41405k.m130407J(string2, "${applicationId}", packageName2, false, 4, null));
        }
        if (string3 != null) {
            String packageName3 = this.context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName3, "context.packageName");
            aVar.m100344c(C41405k.m130407J(string3, "${applicationId}", packageName3, false, 4, null));
        }
        dest.m100388j(aVar.m100342a());
        Unit unit = Unit.f159932a;
        typedArrayObtainAttributes.recycle();
    }
}
