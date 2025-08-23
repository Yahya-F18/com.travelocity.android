package com.expedia.cars.search;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import tl.CarAnalytics;

/* compiled from: CarSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b \u0010!Jx\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u001bR%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u0010\u001fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010!¨\u0006;"}, m122960d2 = {"Lcom/expedia/cars/search/CarsErrorContent;", "", "", "title", "subTitle", "Lrl/f$o;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/search/Action;", "action", "Lcom/expedia/cars/search/FieldErrors;", "fieldError", "", "fareFinderErrors", "Lcom/expedia/cars/search/CarsErrorType;", "errorType", "Ltl/j;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrl/f$o;Lcom/expedia/cars/search/Action;Lcom/expedia/cars/search/FieldErrors;Ljava/util/Map;Lcom/expedia/cars/search/CarsErrorType;Ltl/j;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lrl/f$o;", "component4", "()Lcom/expedia/cars/search/Action;", "component5", "()Lcom/expedia/cars/search/FieldErrors;", "component6", "()Ljava/util/Map;", "component7", "()Lcom/expedia/cars/search/CarsErrorType;", "component8", "()Ltl/j;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lrl/f$o;Lcom/expedia/cars/search/Action;Lcom/expedia/cars/search/FieldErrors;Ljava/util/Map;Lcom/expedia/cars/search/CarsErrorType;Ltl/j;)Lcom/expedia/cars/search/CarsErrorContent;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubTitle", "Lrl/f$o;", "getIcon", "Lcom/expedia/cars/search/Action;", "getAction", "Lcom/expedia/cars/search/FieldErrors;", "getFieldError", "Ljava/util/Map;", "getFareFinderErrors", "Lcom/expedia/cars/search/CarsErrorType;", "getErrorType", "Ltl/j;", "getAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarsErrorContent {
    public static final int $stable = 8;
    private final Action action;
    private final CarAnalytics analytics;

    @NotNull
    private final CarsErrorType errorType;
    private final Map<String, String> fareFinderErrors;
    private final FieldErrors fieldError;
    private final C65668f.Icon icon;
    private final String subTitle;

    @NotNull
    private final String title;

    public CarsErrorContent(@NotNull String title, String str, C65668f.Icon oVar, Action action, FieldErrors fieldErrors, Map<String, String> map, @NotNull CarsErrorType errorType, CarAnalytics c73013j) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.title = title;
        this.subTitle = str;
        this.icon = oVar;
        this.action = action;
        this.fieldError = fieldErrors;
        this.fareFinderErrors = map;
        this.errorType = errorType;
        this.analytics = c73013j;
    }

    public static /* synthetic */ CarsErrorContent copy$default(CarsErrorContent carsErrorContent, String str, String str2, C65668f.Icon oVar, Action action, FieldErrors fieldErrors, Map map, CarsErrorType carsErrorType, CarAnalytics c73013j, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carsErrorContent.title;
        }
        if ((i14 & 2) != 0) {
            str2 = carsErrorContent.subTitle;
        }
        if ((i14 & 4) != 0) {
            oVar = carsErrorContent.icon;
        }
        if ((i14 & 8) != 0) {
            action = carsErrorContent.action;
        }
        if ((i14 & 16) != 0) {
            fieldErrors = carsErrorContent.fieldError;
        }
        if ((i14 & 32) != 0) {
            map = carsErrorContent.fareFinderErrors;
        }
        if ((i14 & 64) != 0) {
            carsErrorType = carsErrorContent.errorType;
        }
        if ((i14 & 128) != 0) {
            c73013j = carsErrorContent.analytics;
        }
        CarsErrorType carsErrorType2 = carsErrorType;
        CarAnalytics c73013j2 = c73013j;
        FieldErrors fieldErrors2 = fieldErrors;
        Map map2 = map;
        return carsErrorContent.copy(str, str2, oVar, action, fieldErrors2, map2, carsErrorType2, c73013j2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: component3, reason: from getter */
    public final C65668f.Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: component5, reason: from getter */
    public final FieldErrors getFieldError() {
        return this.fieldError;
    }

    public final Map<String, String> component6() {
        return this.fareFinderErrors;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final CarsErrorType getErrorType() {
        return this.errorType;
    }

    /* renamed from: component8, reason: from getter */
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CarsErrorContent copy(@NotNull String title, String subTitle, C65668f.Icon icon, Action action, FieldErrors fieldError, Map<String, String> fareFinderErrors, @NotNull CarsErrorType errorType, CarAnalytics analytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new CarsErrorContent(title, subTitle, icon, action, fieldError, fareFinderErrors, errorType, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarsErrorContent)) {
            return false;
        }
        CarsErrorContent carsErrorContent = (CarsErrorContent) other;
        return Intrinsics.m123810e(this.title, carsErrorContent.title) && Intrinsics.m123810e(this.subTitle, carsErrorContent.subTitle) && Intrinsics.m123810e(this.icon, carsErrorContent.icon) && Intrinsics.m123810e(this.action, carsErrorContent.action) && Intrinsics.m123810e(this.fieldError, carsErrorContent.fieldError) && Intrinsics.m123810e(this.fareFinderErrors, carsErrorContent.fareFinderErrors) && this.errorType == carsErrorContent.errorType && Intrinsics.m123810e(this.analytics, carsErrorContent.analytics);
    }

    public final Action getAction() {
        return this.action;
    }

    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CarsErrorType getErrorType() {
        return this.errorType;
    }

    public final Map<String, String> getFareFinderErrors() {
        return this.fareFinderErrors;
    }

    public final FieldErrors getFieldError() {
        return this.fieldError;
    }

    public final C65668f.Icon getIcon() {
        return this.icon;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C65668f.Icon oVar = this.icon;
        int iHashCode3 = (iHashCode2 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        Action action = this.action;
        int iHashCode4 = (iHashCode3 + (action == null ? 0 : action.hashCode())) * 31;
        FieldErrors fieldErrors = this.fieldError;
        int iHashCode5 = (iHashCode4 + (fieldErrors == null ? 0 : fieldErrors.hashCode())) * 31;
        Map<String, String> map = this.fareFinderErrors;
        int iHashCode6 = (((iHashCode5 + (map == null ? 0 : map.hashCode())) * 31) + this.errorType.hashCode()) * 31;
        CarAnalytics c73013j = this.analytics;
        return iHashCode6 + (c73013j != null ? c73013j.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarsErrorContent(title=" + this.title + ", subTitle=" + this.subTitle + ", icon=" + this.icon + ", action=" + this.action + ", fieldError=" + this.fieldError + ", fareFinderErrors=" + this.fareFinderErrors + ", errorType=" + this.errorType + ", analytics=" + this.analytics + ")";
    }

    public /* synthetic */ CarsErrorContent(String str, String str2, C65668f.Icon oVar, Action action, FieldErrors fieldErrors, Map map, CarsErrorType carsErrorType, CarAnalytics c73013j, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : oVar, (i14 & 8) != 0 ? null : action, (i14 & 16) != 0 ? null : fieldErrors, (i14 & 32) != 0 ? null : map, (i14 & 64) != 0 ? CarsErrorType.UNKNOWN : carsErrorType, (i14 & 128) != 0 ? null : c73013j);
    }
}
