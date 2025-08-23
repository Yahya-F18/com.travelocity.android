package t01;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Form.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0002\u0010\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, m122960d2 = {"Lt01/c;", "", "", "formRedirectUrl", "formId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFormRedirectUrl", "setFormRedirectUrl", "(Ljava/lang/String;)V", "b", "getFormId", "setFormId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t01.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Form {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f285553d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_redirect_url")
    @NotNull
    public String formRedirectUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_id")
    @NotNull
    public String formId;

    /* compiled from: Form.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Lt01/c$a;", "", "", "formRedirectUrl", "formId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lt01/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt01/c;", "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t01.c$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public String formRedirectUrl;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public String formId;

        public a(@NotNull String formRedirectUrl, @NotNull String formId) {
            Intrinsics.checkNotNullParameter(formRedirectUrl, "formRedirectUrl");
            Intrinsics.checkNotNullParameter(formId, "formId");
            this.formRedirectUrl = formRedirectUrl;
            this.formId = formId;
        }

        @NotNull
        /* renamed from: a */
        public final Form m222929a() {
            return new Form(this.formRedirectUrl, this.formId);
        }
    }

    /* compiled from: Form.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lt01/c$b;", "", "<init>", "()V", "", "formRedirectUrl", "formId", "Lt01/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lt01/c$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t01.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m222930a(@NotNull String formRedirectUrl, @NotNull String formId) {
            Intrinsics.checkNotNullParameter(formRedirectUrl, "formRedirectUrl");
            Intrinsics.checkNotNullParameter(formId, "formId");
            return new a(formRedirectUrl, formId);
        }

        public Companion() {
        }
    }

    public Form(@NotNull String formRedirectUrl, @NotNull String formId) {
        Intrinsics.checkNotNullParameter(formRedirectUrl, "formRedirectUrl");
        Intrinsics.checkNotNullParameter(formId, "formId");
        this.formRedirectUrl = formRedirectUrl;
        this.formId = formId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Form)) {
            return false;
        }
        Form form = (Form) other;
        return Intrinsics.m123810e(this.formRedirectUrl, form.formRedirectUrl) && Intrinsics.m123810e(this.formId, form.formId);
    }

    public int hashCode() {
        return (this.formRedirectUrl.hashCode() * 31) + this.formId.hashCode();
    }

    @NotNull
    public String toString() {
        return "Form(formRedirectUrl=" + this.formRedirectUrl + ", formId=" + this.formId + ")";
    }
}
