package com.expedia.trips.provider;

import com.expedia.bookings.data.template.Template;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: TripsTemplateProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateProvider;", "", "Luz2/d;", "Lcom/expedia/bookings/data/template/Template;", "template", "<init>", "(Luz2/d;)V", "component1", "()Luz2/d;", "copy", "(Luz2/d;)Lcom/expedia/trips/provider/TripsTemplateProvider;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Luz2/d;", "getTemplate", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsTemplateProvider {
    public static final int $stable = AbstractC76863d.f311893d;

    @NotNull
    private final AbstractC76863d<Template> template;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTemplateProvider() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsTemplateProvider copy$default(TripsTemplateProvider tripsTemplateProvider, AbstractC76863d abstractC76863d, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC76863d = tripsTemplateProvider.template;
        }
        return tripsTemplateProvider.copy(abstractC76863d);
    }

    @NotNull
    public final AbstractC76863d<Template> component1() {
        return this.template;
    }

    @NotNull
    public final TripsTemplateProvider copy(@NotNull AbstractC76863d<Template> template) {
        Intrinsics.checkNotNullParameter(template, "template");
        return new TripsTemplateProvider(template);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsTemplateProvider) && Intrinsics.m123810e(this.template, ((TripsTemplateProvider) other).template);
    }

    @NotNull
    public final AbstractC76863d<Template> getTemplate() {
        return this.template;
    }

    public int hashCode() {
        return this.template.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsTemplateProvider(template=" + this.template + ")";
    }

    public TripsTemplateProvider(@NotNull AbstractC76863d<Template> template) {
        Intrinsics.checkNotNullParameter(template, "template");
        this.template = template;
    }

    public /* synthetic */ TripsTemplateProvider(AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
    }
}
