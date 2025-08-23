package androidx.view;

import android.content.res.Resources;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: EdgeToEdge.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 \u00172\u00020\u0001:\u0001\u000fB5\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0013R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Landroidx/activity/x;", "", "", "lightScrim", "darkScrim", "nightMode", "Lkotlin/Function1;", "Landroid/content/res/Resources;", "", "detectDarkMode", "<init>", "(IIILkotlin/jvm/functions/Function1;)V", "isDark", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "getDarkScrim$activity_release", "()I", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.activity.x */
/* loaded from: classes.dex */
public final class C1529x {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int lightScrim;

    /* renamed from: b, reason: from kotlin metadata */
    public final int darkScrim;

    /* renamed from: c, reason: from kotlin metadata */
    public final int nightMode;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Resources, Boolean> detectDarkMode;

    /* compiled from: EdgeToEdge.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/activity/x$a;", "", "<init>", "()V", "", "lightScrim", "darkScrim", "Lkotlin/Function1;", "Landroid/content/res/Resources;", "", "detectDarkMode", "Landroidx/activity/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILkotlin/jvm/functions/Function1;)Landroidx/activity/x;", "scrim", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(II)Landroidx/activity/x;", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.x$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: EdgeToEdge.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/res/Resources;", "resources", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.activity.x$a$a, reason: collision with other inner class name */
        public static final class C89061a extends Lambda implements Function1<Resources, Boolean> {

            /* renamed from: d */
            public static final C89061a f7330d = new C89061a();

            public C89061a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull Resources resources) {
                Intrinsics.checkNotNullParameter(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }
        }

        /* compiled from: EdgeToEdge.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/res/Resources;", "<anonymous parameter 0>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.activity.x$a$b */
        public static final class b extends Lambda implements Function1<Resources, Boolean> {

            /* renamed from: d */
            public static final b f7331d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull Resources resources) {
                Intrinsics.checkNotNullParameter(resources, "<anonymous parameter 0>");
                return Boolean.FALSE;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ C1529x m4827b(Companion companion, int i14, int i15, Function1 function1, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                function1 = C89061a.f7330d;
            }
            return companion.m4828a(i14, i15, function1);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        /* renamed from: a */
        public final C1529x m4828a(int lightScrim, int darkScrim, @NotNull Function1<? super Resources, Boolean> detectDarkMode) {
            Intrinsics.checkNotNullParameter(detectDarkMode, "detectDarkMode");
            return new C1529x(lightScrim, darkScrim, 0, detectDarkMode, null);
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public final C1529x m4829c(int scrim, int darkScrim) {
            return new C1529x(scrim, darkScrim, 1, b.f7331d, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C1529x(int i14, int i15, int i16, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16, function1);
    }

    @NotNull
    /* renamed from: a */
    public final Function1<Resources, Boolean> m4824a() {
        return this.detectDarkMode;
    }

    /* renamed from: b, reason: from getter */
    public final int getNightMode() {
        return this.nightMode;
    }

    /* renamed from: c */
    public final int m4826c(boolean isDark) {
        if (this.nightMode == 0) {
            return 0;
        }
        return isDark ? this.darkScrim : this.lightScrim;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1529x(int i14, int i15, int i16, Function1<? super Resources, Boolean> function1) {
        this.lightScrim = i14;
        this.darkScrim = i15;
        this.nightMode = i16;
        this.detectDarkMode = function1;
    }
}
