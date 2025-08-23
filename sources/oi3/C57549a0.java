package oi3;

import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.facebook.C18749v;
import com.facebook.EnumC18603e0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: Logger.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ)\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00042\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u001a\u0010!\u001a\u00060\u001ej\u0002`\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010 R*\u0010(\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Loi3/a0;", "", "Lcom/facebook/e0;", "behavior", "", "tag", "<init>", "(Lcom/facebook/e0;Ljava/lang/String;)V", "", "e", "()V", "string", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)V", "b", "format", "", "args", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;[Ljava/lang/Object;)V", Element.JSON_PROPERTY_KEY, "value", "d", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "g", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/facebook/e0;", "Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "contents", "", "I", "getPriority", "()I", "setPriority", "(I)V", "priority", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.a0 */
/* loaded from: classes8.dex */
public final class C57549a0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final HashMap<String, String> f228732f = new HashMap<>();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC18603e0 behavior;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public StringBuilder contents;

    /* renamed from: d, reason: from kotlin metadata */
    public int priority;

    /* compiled from: Logger.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0014\"\u00020\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR0\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Loi3/a0$a;", "", "<init>", "()V", "", "original", "replace", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "accessToken", "d", "(Ljava/lang/String;)V", "Lcom/facebook/e0;", "behavior", "tag", "string", "b", "(Lcom/facebook/e0;Ljava/lang/String;Ljava/lang/String;)V", "format", "", "args", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/facebook/e0;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "", "priority", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/e0;ILjava/lang/String;Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "LOG_TAG_BASE", "Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "stringsToReplace", "Ljava/util/HashMap;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.a0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m179789a(@NotNull EnumC18603e0 behavior, int priority, @NotNull String tag, @NotNull String string) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(string, "string");
            if (C18749v.m49416H(behavior)) {
                String strM179794f = m179794f(string);
                if (!C41405k.m130413P(tag, "FacebookSDK.", false, 2, null)) {
                    tag = Intrinsics.m123821p("FacebookSDK.", tag);
                }
                Log.println(priority, tag, strM179794f);
                if (behavior == EnumC18603e0.DEVELOPER_ERRORS) {
                    new Exception().printStackTrace();
                }
            }
        }

        @JvmStatic
        /* renamed from: b */
        public final void m179790b(@NotNull EnumC18603e0 behavior, @NotNull String tag, @NotNull String string) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(string, "string");
            m179789a(behavior, 3, tag, string);
        }

        @JvmStatic
        /* renamed from: c */
        public final void m179791c(@NotNull EnumC18603e0 behavior, @NotNull String tag, @NotNull String format, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            if (C18749v.m49416H(behavior)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                m179789a(behavior, 3, tag, str);
            }
        }

        @JvmStatic
        /* renamed from: d */
        public final synchronized void m179792d(@NotNull String accessToken) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            C18749v c18749v = C18749v.f61004a;
            if (!C18749v.m49416H(EnumC18603e0.INCLUDE_ACCESS_TOKENS)) {
                m179793e(accessToken, "ACCESS_TOKEN_REMOVED");
            }
        }

        @JvmStatic
        /* renamed from: e */
        public final synchronized void m179793e(@NotNull String original, @NotNull String replace) {
            Intrinsics.checkNotNullParameter(original, "original");
            Intrinsics.checkNotNullParameter(replace, "replace");
            C57549a0.f228732f.put(original, replace);
        }

        /* renamed from: f */
        public final synchronized String m179794f(String string) {
            String strM130407J;
            strM130407J = string;
            for (Map.Entry entry : C57549a0.f228732f.entrySet()) {
                strM130407J = C41405k.m130407J(strM130407J, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
            }
            return strM130407J;
        }

        public Companion() {
        }
    }

    public C57549a0(@NotNull EnumC18603e0 behavior, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.priority = 3;
        this.behavior = behavior;
        this.tag = Intrinsics.m123821p("FacebookSDK.", C57571l0.m180002k(tag, "tag"));
        this.contents = new StringBuilder();
    }

    /* renamed from: b */
    public final void m179783b(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (m179788g()) {
            this.contents.append(string);
        }
    }

    /* renamed from: c */
    public final void m179784c(@NotNull String format, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        if (m179788g()) {
            StringBuilder sb4 = this.contents;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            sb4.append(str);
        }
    }

    /* renamed from: d */
    public final void m179785d(@NotNull String key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        m179784c("  %s:\t%s\n", key, value);
    }

    /* renamed from: e */
    public final void m179786e() {
        String string = this.contents.toString();
        Intrinsics.checkNotNullExpressionValue(string, "contents.toString()");
        m179787f(string);
        this.contents = new StringBuilder();
    }

    /* renamed from: f */
    public final void m179787f(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        INSTANCE.m179789a(this.behavior, this.priority, this.tag, string);
    }

    /* renamed from: g */
    public final boolean m179788g() {
        C18749v c18749v = C18749v.f61004a;
        return C18749v.m49416H(this.behavior);
    }
}
