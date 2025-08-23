package t01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormPresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*+B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, m122960d2 = {"Lt01/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lt01/a;", "event", "Lt01/b;", "experience", "Lt01/c;", "form", "Lt01/e;", "virtualAgent", "<init>", "(Lt01/a;Lt01/b;Lt01/c;Lt01/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lt01/a;", "getEvent", "()Lt01/a;", "setEvent", "(Lt01/a;)V", "e", "Lt01/b;", "getExperience", "()Lt01/b;", "setExperience", "(Lt01/b;)V", PhoneLaunchActivity.TAG, "Lt01/c;", "getForm", "()Lt01/c;", "setForm", "(Lt01/c;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t01.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class FormPresented implements Event {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f285559h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form")
    @NotNull
    public Form form;

    /* compiled from: FormPresented.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lt01/d$a;", "", "Lt01/a;", "event", "Lt01/b;", "experience", "Lt01/c;", "form", "<init>", "(Lt01/a;Lt01/b;Lt01/c;)V", "Lt01/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt01/d;", "Lt01/a;", "b", "Lt01/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt01/c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t01.d$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public Form form;

        public a(@NotNull Event event, @NotNull Experience experience, @NotNull Form form) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(form, "form");
            this.event = event;
            this.experience = experience;
            this.form = form;
        }

        @NotNull
        /* renamed from: a */
        public final FormPresented m222931a() {
            return new FormPresented(this.event, this.experience, this.form, null);
        }
    }

    /* compiled from: FormPresented.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lt01/d$b;", "", "<init>", "()V", "Lt01/a;", "event", "Lt01/b;", "experience", "Lt01/c;", "form", "Lt01/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt01/a;Lt01/b;Lt01/c;)Lt01/d$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t01.d$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m222932a(@NotNull Event event, @NotNull Experience experience, @NotNull Form form) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(form, "form");
            return new a(event, experience, form);
        }

        public Companion() {
        }
    }

    public FormPresented(@NotNull Event event, @NotNull Experience experience, @NotNull Form form, C71270e c71270e) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(form, "form");
        this.event = event;
        this.experience = experience;
        this.form = form;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormPresented)) {
            return false;
        }
        FormPresented formPresented = (FormPresented) other;
        return Intrinsics.m123810e(this.event, formPresented.event) && Intrinsics.m123810e(this.experience, formPresented.experience) && Intrinsics.m123810e(this.form, formPresented.form) && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        return ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.form.hashCode()) * 31;
    }

    @NotNull
    public String toString() {
        return "FormPresented(event=" + this.event + ", experience=" + this.experience + ", form=" + this.form + ", virtualAgent=" + ((Object) null) + ")";
    }

    public /* synthetic */ FormPresented(Event event, Experience experience, Form form, C71270e c71270e, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, experience, form, (i14 & 8) != 0 ? null : c71270e);
    }
}
