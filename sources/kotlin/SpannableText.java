package kotlin;

import ai.EgLabsTripCollaborationOnboardingScreenQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnBoardingScreen.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lhj2/u;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lai/a$m;", "content", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "Ljava/util/List;", "()Ljava/util/List;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hj2.u, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SpannableText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgLabsTripCollaborationOnboardingScreenQuery.ResourceLink> content;

    public SpannableText(@NotNull String text, @NotNull List<EgLabsTripCollaborationOnboardingScreenQuery.ResourceLink> content) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(content, "content");
        this.text = text;
        this.content = content;
    }

    @NotNull
    /* renamed from: a */
    public final List<EgLabsTripCollaborationOnboardingScreenQuery.ResourceLink> m95524a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: c */
    public final void m95526c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpannableText)) {
            return false;
        }
        SpannableText spannableText = (SpannableText) other;
        return Intrinsics.m123810e(this.text, spannableText.text) && Intrinsics.m123810e(this.content, spannableText.content);
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpannableText(text=" + this.text + ", content=" + this.content + ")";
    }
}
