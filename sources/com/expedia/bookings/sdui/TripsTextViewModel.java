package com.expedia.bookings.sdui;

import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z43.InterfaceC86841c;

/* compiled from: TripsTextViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsTextViewModel;", "Lz43/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource;", "graphic", "", "trailingGraphic", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/DrawableResource;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource;Ljava/util/List;)Lcom/expedia/bookings/sdui/TripsTextViewModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lcom/expedia/bookings/data/DrawableResource;", "getGraphic", "Ljava/util/List;", "getTrailingGraphic", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsTextViewModel implements InterfaceC86841c {
    public static final int $stable = 8;
    private final DrawableResource graphic;
    private final String text;
    private final List<DrawableResource> trailingGraphic;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTextViewModel(String str, DrawableResource drawableResource, List<? extends DrawableResource> list) {
        this.text = str;
        this.graphic = drawableResource;
        this.trailingGraphic = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsTextViewModel copy$default(TripsTextViewModel tripsTextViewModel, String str, DrawableResource drawableResource, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsTextViewModel.text;
        }
        if ((i14 & 2) != 0) {
            drawableResource = tripsTextViewModel.graphic;
        }
        if ((i14 & 4) != 0) {
            list = tripsTextViewModel.trailingGraphic;
        }
        return tripsTextViewModel.copy(str, drawableResource, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final DrawableResource getGraphic() {
        return this.graphic;
    }

    public final List<DrawableResource> component3() {
        return this.trailingGraphic;
    }

    @NotNull
    public final TripsTextViewModel copy(String text, DrawableResource graphic, List<? extends DrawableResource> trailingGraphic) {
        return new TripsTextViewModel(text, graphic, trailingGraphic);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTextViewModel)) {
            return false;
        }
        TripsTextViewModel tripsTextViewModel = (TripsTextViewModel) other;
        return Intrinsics.m123810e(this.text, tripsTextViewModel.text) && Intrinsics.m123810e(this.graphic, tripsTextViewModel.graphic) && Intrinsics.m123810e(this.trailingGraphic, tripsTextViewModel.trailingGraphic);
    }

    @Override // z43.InterfaceC86841c
    public DrawableResource getGraphic() {
        return this.graphic;
    }

    @Override // z43.InterfaceC86841c
    public String getText() {
        return this.text;
    }

    @Override // z43.InterfaceC86841c
    public List<DrawableResource> getTrailingGraphic() {
        return this.trailingGraphic;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DrawableResource drawableResource = this.graphic;
        int iHashCode2 = (iHashCode + (drawableResource == null ? 0 : drawableResource.hashCode())) * 31;
        List<DrawableResource> list = this.trailingGraphic;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsTextViewModel(text=" + this.text + ", graphic=" + this.graphic + ", trailingGraphic=" + this.trailingGraphic + ")";
    }
}
