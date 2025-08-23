package c23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenRoute.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lc23/f;", "", "", PlaceTypes.ROUTE, "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc23/f$a;", "Lc23/f$b;", "Lc23/f$c;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c23.f */
/* loaded from: classes3.dex */
public abstract class AbstractC7439f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String route;

    /* compiled from: ScreenRoute.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lc23/f$a;", "Lc23/f;", "<init>", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c23.f$a */
    public static final class a extends AbstractC7439f {

        /* renamed from: b */
        @NotNull
        public static final a f38447b = new a();

        public a() {
            super("forgotpasswordnative", null);
        }
    }

    /* compiled from: ScreenRoute.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lc23/f$b;", "Lc23/f;", "<init>", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c23.f$b */
    public static final class b extends AbstractC7439f {

        /* renamed from: b */
        @NotNull
        public static final b f38448b = new b();

        public b() {
            super("login", null);
        }
    }

    /* compiled from: ScreenRoute.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lc23/f$c;", "Lc23/f;", "<init>", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c23.f$c */
    public static final class c extends AbstractC7439f {

        /* renamed from: b */
        @NotNull
        public static final c f38449b = new c();

        public c() {
            super("signup", null);
        }
    }

    public /* synthetic */ AbstractC7439f(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    public AbstractC7439f(String str) {
        this.route = str;
    }
}
