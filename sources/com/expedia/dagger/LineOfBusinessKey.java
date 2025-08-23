package com.expedia.dagger;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;

/* compiled from: LineOfBusinessKey.kt */
@Target({ElementType.METHOD})
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/dagger/LineOfBusinessKey;", "", "value", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention
/* loaded from: classes5.dex */
public @interface LineOfBusinessKey {
    LineOfBusiness value();
}
