package kotlin;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.app.C3733c;
import androidx.navigation.C4603R;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.AbstractC33737j0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: ActivityNavigator.kt */
@AbstractC33737j0.b("activity")
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001f \u0016B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, m122960d2 = {"Li7/c;", "Li7/j0;", "Li7/c$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "l", "()Li7/c$b;", "", "k", "()Z", "destination", "Landroid/os/Bundle;", "args", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "Li7/u;", "m", "(Li7/c$b;Landroid/os/Bundle;Li7/d0;Li7/j0$a;)Li7/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "hostActivity", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.c */
/* loaded from: classes12.dex */
public class C33722c extends AbstractC33737j0<b> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public final Activity hostActivity;

    /* compiled from: ActivityNavigator.kt */
    @Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\tJ\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R(\u0010/\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010!R(\u00103\u001a\u0004\u0018\u00010\u00132\b\u0010*\u001a\u0004\u0018\u00010\u00138F@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00068F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b7\u0010!¨\u00068"}, m122960d2 = {"Li7/c$b;", "Li7/u;", "Li7/j0;", "activityNavigator", "<init>", "(Li7/j0;)V", "", "dataPattern", "S", "(Ljava/lang/String;)Li7/c$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "C", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "packageName", "T", "Landroid/content/ComponentName;", "name", "Q", "(Landroid/content/ComponentName;)Li7/c$b;", "action", "P", "Landroid/net/Uri;", "data", "R", "(Landroid/net/Uri;)Li7/c$b;", "", "J", "()Z", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Intent;", "<set-?>", "o", "Landroid/content/Intent;", "N", "()Landroid/content/Intent;", CancelUrlParams.intent, "p", "Ljava/lang/String;", "M", CarsTestingTags.CHECKBOX_COMPONENT, "Landroid/content/ComponentName;", "L", "()Landroid/content/ComponentName;", "K", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.c$b */
    public static class b extends C33752u {

        /* renamed from: o, reason: from kotlin metadata */
        public Intent intent;

        /* renamed from: p, reason: from kotlin metadata */
        public String dataPattern;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AbstractC33737j0<? extends b> activityNavigator) {
            super(activityNavigator);
            Intrinsics.checkNotNullParameter(activityNavigator, "activityNavigator");
        }

        @Override // kotlin.C33752u
        /* renamed from: C */
        public void mo100029C(@NotNull Context context, @NotNull AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.mo100029C(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, C4603R.styleable.ActivityNavigator);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…tyNavigator\n            )");
            String string = typedArrayObtainAttributes.getString(C4603R.styleable.ActivityNavigator_targetPackage);
            if (string != null) {
                String packageName = context.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
                string = C41405k.m130407J(string, "${applicationId}", packageName, false, 4, null);
            }
            m100039T(string);
            String string2 = typedArrayObtainAttributes.getString(C4603R.styleable.ActivityNavigator_android_name);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                m100036Q(new ComponentName(context, string2));
            }
            m100035P(typedArrayObtainAttributes.getString(C4603R.styleable.ActivityNavigator_action));
            String string3 = typedArrayObtainAttributes.getString(C4603R.styleable.ActivityNavigator_data);
            if (string3 != null) {
                m100037R(Uri.parse(string3));
            }
            m100038S(typedArrayObtainAttributes.getString(C4603R.styleable.ActivityNavigator_dataPattern));
            typedArrayObtainAttributes.recycle();
        }

        @Override // kotlin.C33752u
        /* renamed from: J */
        public boolean mo100030J() {
            return false;
        }

        /* renamed from: K */
        public final String m100031K() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        /* renamed from: L */
        public final ComponentName m100032L() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        /* renamed from: M, reason: from getter */
        public final String getDataPattern() {
            return this.dataPattern;
        }

        /* renamed from: N, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        @NotNull
        /* renamed from: P */
        public final b m100035P(String action) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m123812g(intent);
            intent.setAction(action);
            return this;
        }

        @NotNull
        /* renamed from: Q */
        public final b m100036Q(ComponentName name) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m123812g(intent);
            intent.setComponent(name);
            return this;
        }

        @NotNull
        /* renamed from: R */
        public final b m100037R(Uri data) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m123812g(intent);
            intent.setData(data);
            return this;
        }

        @NotNull
        /* renamed from: S */
        public final b m100038S(String dataPattern) {
            this.dataPattern = dataPattern;
            return this;
        }

        @NotNull
        /* renamed from: T */
        public final b m100039T(String packageName) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            Intrinsics.m123812g(intent);
            intent.setPackage(packageName);
            return this;
        }

        @Override // kotlin.C33752u
        public boolean equals(Object other) {
            if (other != null && (other instanceof b) && super.equals(other)) {
                Intent intent = this.intent;
                if ((intent != null ? intent.filterEquals(((b) other).intent) : ((b) other).intent == null) && Intrinsics.m123810e(this.dataPattern, ((b) other).dataPattern)) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.C33752u
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.intent;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.dataPattern;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.C33752u
        @NotNull
        public String toString() {
            ComponentName componentNameM100032L = m100032L();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(super.toString());
            if (componentNameM100032L != null) {
                sb4.append(" class=");
                sb4.append(componentNameM100032L.getClassName());
            } else {
                String strM100031K = m100031K();
                if (strM100031K != null) {
                    sb4.append(" action=");
                    sb4.append(strM100031K);
                }
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }
    }

    /* compiled from: ActivityNavigator.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\bB\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Li7/c$c;", "Li7/j0$a;", "", "flags", "Landroidx/core/app/c;", "activityOptions", "<init>", "(ILandroidx/core/app/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", "Landroidx/core/app/c;", "()Landroidx/core/app/c;", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.c$c */
    public static final class c implements AbstractC33737j0.a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int flags;

        /* renamed from: b, reason: from kotlin metadata */
        public final C3733c activityOptions;

        /* compiled from: ActivityNavigator.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000f"}, m122960d2 = {"Li7/c$c$a;", "", "<init>", "()V", "", "flags", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Li7/c$c$a;", "Li7/c$c;", "b", "()Li7/c$c;", "I", "Landroidx/core/app/c;", "Landroidx/core/app/c;", "activityOptions", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: i7.c$c$a */
        public static final class a {

            /* renamed from: a, reason: from kotlin metadata */
            public int flags;

            /* renamed from: b, reason: from kotlin metadata */
            public C3733c activityOptions;

            @NotNull
            /* renamed from: a */
            public final a m100042a(int flags) {
                this.flags = flags | this.flags;
                return this;
            }

            @NotNull
            /* renamed from: b */
            public final c m100043b() {
                return new c(this.flags, this.activityOptions);
            }
        }

        public c(int i14, C3733c c3733c) {
            this.flags = i14;
            this.activityOptions = c3733c;
        }

        /* renamed from: a, reason: from getter */
        public final C3733c getActivityOptions() {
            return this.activityOptions;
        }

        /* renamed from: b, reason: from getter */
        public final int getFlags() {
            return this.flags;
        }
    }

    /* compiled from: ActivityNavigator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/content/Context;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroid/content/Context;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.c$d */
    public static final class d extends Lambda implements Function1<Context, Context> {

        /* renamed from: d */
        public static final d f127342d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke(@NotNull Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof ContextWrapper) {
                return ((ContextWrapper) it).getBaseContext();
            }
            return null;
        }
    }

    public C33722c(@NotNull Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Iterator it = SequencesKt__SequencesKt.m130115i(context, d.f127342d).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.hostActivity = (Activity) next;
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: k */
    public boolean mo100026k() {
        Activity activity = this.hostActivity;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // kotlin.AbstractC33737j0
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public b mo100024a() {
        return new b(this);
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C33752u mo100025d(@NotNull b destination, Bundle args, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        C3733c activityOptions;
        Intent intent;
        int intExtra;
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination.getIntent() == null) {
            throw new IllegalStateException(("Destination " + destination.getId() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.getIntent());
        if (args != null) {
            intent2.putExtras(args);
            String dataPattern = destination.getDataPattern();
            if (dataPattern != null && dataPattern.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(dataPattern);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (!args.containsKey(strGroup)) {
                        throw new IllegalArgumentException("Could not find " + strGroup + " in " + args + " to fill data pattern " + dataPattern);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(String.valueOf(args.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z14 = navigatorExtras instanceof c;
        if (z14) {
            intent2.addFlags(((c) navigatorExtras).getFlags());
        }
        if (this.hostActivity == null) {
            intent2.addFlags(268435456);
        }
        if (navOptions != null && navOptions.getSingleTop()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.hostActivity;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.getId());
        Resources resources = this.context.getResources();
        if (navOptions != null) {
            int iM100063c = navOptions.getPopEnterAnim();
            int iM100064d = navOptions.getPopExitAnim();
            if ((iM100063c <= 0 || !Intrinsics.m123810e(resources.getResourceTypeName(iM100063c), "animator")) && (iM100064d <= 0 || !Intrinsics.m123810e(resources.getResourceTypeName(iM100064d), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", iM100063c);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", iM100064d);
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(iM100063c) + " and popExit resource " + resources.getResourceName(iM100064d) + " when launching " + destination);
            }
        }
        if (!z14 || (activityOptions = ((c) navigatorExtras).getActivityOptions()) == null) {
            this.context.startActivity(intent2);
        } else {
            C0149a.startActivity(this.context, intent2, activityOptions.mo16232c());
        }
        if (navOptions == null || this.hostActivity == null) {
            return null;
        }
        int iM100061a = navOptions.getEnterAnim();
        int iM100062b = navOptions.getExitAnim();
        if ((iM100061a <= 0 || !Intrinsics.m123810e(resources.getResourceTypeName(iM100061a), "animator")) && (iM100062b <= 0 || !Intrinsics.m123810e(resources.getResourceTypeName(iM100062b), "animator"))) {
            if (iM100061a < 0 && iM100062b < 0) {
                return null;
            }
            this.hostActivity.overridePendingTransition(C41123b.m123969g(iM100061a, 0), C41123b.m123969g(iM100062b, 0));
            return null;
        }
        Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(iM100061a) + " and exit resource " + resources.getResourceName(iM100062b) + "when launching " + destination);
        return null;
    }
}
