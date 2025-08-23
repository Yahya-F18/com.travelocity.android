package com.expedia.bookings.data.hotels;

import com.expedia.bookings.data.packages.PackageOfferModel;
import com.expedia.bookings.data.sdui.trips.SDUITripsSaveItem;
import com.expedia.bookings.utils.Constants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Hotel.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\"\u0010'\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R$\u0010*\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R$\u0010-\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\"\u00100\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001f\u001a\u0004\b1\u0010!\"\u0004\b2\u0010#R\"\u00103\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\"\u00106\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001f\u001a\u0004\b7\u0010!\"\u0004\b8\u0010#R\"\u00109\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u001f\u001a\u0004\b:\u0010!\"\u0004\b;\u0010#R\"\u0010<\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u001f\u001a\u0004\b=\u0010!\"\u0004\b>\u0010#R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010F\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001f\u001a\u0004\bG\u0010!\"\u0004\bH\u0010#R\"\u0010I\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010A\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER\"\u0010L\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0018\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u0010\u001cR\"\u0010O\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0018\u001a\u0004\bP\u0010\u001a\"\u0004\bQ\u0010\u001cR$\u0010R\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u001f\u001a\u0004\bS\u0010!\"\u0004\bT\u0010#R$\u0010U\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010\u001f\u001a\u0004\bV\u0010!\"\u0004\bW\u0010#R$\u0010Y\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010`\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010f\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010\u001f\u001a\u0004\bg\u0010!\"\u0004\bh\u0010#R$\u0010i\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010\u001f\u001a\u0004\bj\u0010!\"\u0004\bk\u0010#R\"\u0010l\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0018\u001a\u0004\bm\u0010\u001a\"\u0004\bn\u0010\u001cR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010v\u001a\u00020o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010q\u001a\u0004\bw\u0010s\"\u0004\bx\u0010uR\"\u0010y\u001a\u00020o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010q\u001a\u0004\bz\u0010s\"\u0004\b{\u0010uR\"\u0010|\u001a\u00020o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010q\u001a\u0004\b}\u0010s\"\u0004\b~\u0010uR&\u0010\u007f\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010\u001f\u001a\u0005\b\u0080\u0001\u0010!\"\u0005\b\u0081\u0001\u0010#R(\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010\u001f\u001a\u0005\b\u0083\u0001\u0010!\"\u0005\b\u0084\u0001\u0010#R(\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010\u001f\u001a\u0005\b\u0086\u0001\u0010!\"\u0005\b\u0087\u0001\u0010#R.\u0010\u0088\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010\u0011\u001a\u0005\b\u0089\u0001\u0010\u0013\"\u0005\b\u008a\u0001\u0010\u0015R&\u0010\u008b\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010\u001f\u001a\u0005\b\u008c\u0001\u0010!\"\u0005\b\u008d\u0001\u0010#R*\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u008f\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u0094\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0090\u0001\u001a\u0006\b\u0094\u0001\u0010\u0091\u0001\"\u0006\b\u0095\u0001\u0010\u0093\u0001R*\u0010\u0096\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0090\u0001\u001a\u0006\b\u0096\u0001\u0010\u0091\u0001\"\u0006\b\u0097\u0001\u0010\u0093\u0001R*\u0010\u0098\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0090\u0001\u001a\u0006\b\u0098\u0001\u0010\u0091\u0001\"\u0006\b\u0099\u0001\u0010\u0093\u0001R(\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010\u001f\u001a\u0005\b\u009b\u0001\u0010!\"\u0005\b\u009c\u0001\u0010#R(\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010\u001f\u001a\u0005\b\u009e\u0001\u0010!\"\u0005\b\u009f\u0001\u0010#R*\u0010 \u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010\u0090\u0001\u001a\u0006\b¡\u0001\u0010\u0091\u0001\"\u0006\b¢\u0001\u0010\u0093\u0001R&\u0010£\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010\u001f\u001a\u0005\b¤\u0001\u0010!\"\u0005\b¥\u0001\u0010#R&\u0010¦\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010\u001f\u001a\u0005\b§\u0001\u0010!\"\u0005\b¨\u0001\u0010#R*\u0010©\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010\u0090\u0001\u001a\u0006\bª\u0001\u0010\u0091\u0001\"\u0006\b«\u0001\u0010\u0093\u0001R*\u0010¬\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u0090\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0091\u0001\"\u0006\b®\u0001\u0010\u0093\u0001R*\u0010¯\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010\u0090\u0001\u001a\u0006\b°\u0001\u0010\u0091\u0001\"\u0006\b±\u0001\u0010\u0093\u0001R&\u0010²\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010\u001f\u001a\u0005\b³\u0001\u0010!\"\u0005\b´\u0001\u0010#R*\u0010µ\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010\u0090\u0001\u001a\u0006\bµ\u0001\u0010\u0091\u0001\"\u0006\b¶\u0001\u0010\u0093\u0001R*\u0010·\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010\u0090\u0001\u001a\u0006\b·\u0001\u0010\u0091\u0001\"\u0006\b¸\u0001\u0010\u0093\u0001R*\u0010¹\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010\u0090\u0001\u001a\u0006\b¹\u0001\u0010\u0091\u0001\"\u0006\bº\u0001\u0010\u0093\u0001R*\u0010»\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010\u0090\u0001\u001a\u0006\b»\u0001\u0010\u0091\u0001\"\u0006\b¼\u0001\u0010\u0093\u0001R*\u0010½\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010\u0090\u0001\u001a\u0006\b½\u0001\u0010\u0091\u0001\"\u0006\b¾\u0001\u0010\u0093\u0001R*\u0010¿\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¿\u0001\u0010\u0090\u0001\u001a\u0006\b¿\u0001\u0010\u0091\u0001\"\u0006\bÀ\u0001\u0010\u0093\u0001R(\u0010Á\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010\u001f\u001a\u0005\bÂ\u0001\u0010!\"\u0005\bÃ\u0001\u0010#R,\u0010Å\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R(\u0010Ë\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bË\u0001\u0010\u001f\u001a\u0005\bÌ\u0001\u0010!\"\u0005\bÍ\u0001\u0010#R*\u0010Î\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010\u0090\u0001\u001a\u0006\bÎ\u0001\u0010\u0091\u0001\"\u0006\bÏ\u0001\u0010\u0093\u0001R(\u0010Ð\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010\u001f\u001a\u0005\bÑ\u0001\u0010!\"\u0005\bÒ\u0001\u0010#R.\u0010Ó\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÓ\u0001\u0010\u0011\u001a\u0005\bÔ\u0001\u0010\u0013\"\u0005\bÕ\u0001\u0010\u0015R/\u0010×\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ö\u0001\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b×\u0001\u0010\u0011\u001a\u0005\bØ\u0001\u0010\u0013\"\u0005\bÙ\u0001\u0010\u0015R(\u0010Ú\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÚ\u0001\u0010\u001f\u001a\u0005\bÛ\u0001\u0010!\"\u0005\bÜ\u0001\u0010#R(\u0010Ý\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÝ\u0001\u0010\u001f\u001a\u0005\bÞ\u0001\u0010!\"\u0005\bß\u0001\u0010#R.\u0010à\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bà\u0001\u0010\u0011\u001a\u0005\bá\u0001\u0010\u0013\"\u0005\bâ\u0001\u0010\u0015R,\u0010ä\u0001\u001a\u0005\u0018\u00010ã\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R,\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R*\u0010ñ\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bñ\u0001\u0010\u0090\u0001\u001a\u0006\bñ\u0001\u0010\u0091\u0001\"\u0006\bò\u0001\u0010\u0093\u0001R(\u0010ó\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bó\u0001\u0010\u001f\u001a\u0005\bô\u0001\u0010!\"\u0005\bõ\u0001\u0010#R,\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b÷\u0001\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001R(\u0010ý\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bý\u0001\u0010\u001f\u001a\u0005\bþ\u0001\u0010!\"\u0005\bÿ\u0001\u0010#R.\u0010\u0080\u0002\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0002\u0010\u0011\u001a\u0005\b\u0081\u0002\u0010\u0013\"\u0005\b\u0082\u0002\u0010\u0015R,\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002\"\u0006\b\u0088\u0002\u0010\u0089\u0002R:\u0010\u008b\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u008a\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002\"\u0006\b\u008f\u0002\u0010\u0090\u0002R/\u0010\u0092\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0091\u0002\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0002\u0010\u0011\u001a\u0005\b\u0093\u0002\u0010\u0013\"\u0005\b\u0094\u0002\u0010\u0015R/\u0010\u0096\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0095\u0002\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0002\u0010\u0011\u001a\u0005\b\u0097\u0002\u0010\u0013\"\u0005\b\u0098\u0002\u0010\u0015R*\u0010\u0099\u0002\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0002\u0010\u0090\u0001\u001a\u0006\b\u0099\u0002\u0010\u0091\u0001\"\u0006\b\u009a\u0002\u0010\u0093\u0001R(\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0002\u0010\u001f\u001a\u0005\b\u009c\u0002\u0010!\"\u0005\b\u009d\u0002\u0010#R,\u0010\u009f\u0002\u001a\u0005\u0018\u00010\u009e\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002\"\u0006\b£\u0002\u0010¤\u0002R,\u0010¦\u0002\u001a\u0005\u0018\u00010¥\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0002\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002\"\u0006\bª\u0002\u0010«\u0002R,\u0010\u00ad\u0002\u001a\u0005\u0018\u00010¬\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002\"\u0006\b±\u0002\u0010²\u0002R\u0015\u0010³\u0002\u001a\u00030\u008e\u00018F¢\u0006\b\u001a\u0006\b³\u0002\u0010\u0091\u0001R\u0013\u0010µ\u0002\u001a\u00020o8F¢\u0006\u0007\u001a\u0005\b´\u0002\u0010s¨\u0006¶\u0002"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/Hotel;", "", "<init>", "()V", "Lcom/expedia/bookings/data/hotels/PropertyBadge;", "primaryBadge", "Lcom/expedia/bookings/data/hotels/PropertyBadge;", "getPrimaryBadge", "()Lcom/expedia/bookings/data/hotels/PropertyBadge;", "setPrimaryBadge", "(Lcom/expedia/bookings/data/hotels/PropertyBadge;)V", "secondaryBadge", "getSecondaryBadge", "setSecondaryBadge", "", "Lcom/expedia/bookings/data/hotels/PropertyEnrichedMessage;", "featuredMessages", "Ljava/util/List;", "getFeaturedMessages", "()Ljava/util/List;", "setFeaturedMessages", "(Ljava/util/List;)V", "", "sortIndex", "I", "getSortIndex", "()I", "setSortIndex", "(I)V", "", "hotelId", "Ljava/lang/String;", "getHotelId", "()Ljava/lang/String;", "setHotelId", "(Ljava/lang/String;)V", Constants.LOCALIZED_NAME, "getLocalizedName", "setLocalizedName", PlaceTypes.ADDRESS, "getAddress", "setAddress", "city", "getCity", "setCity", "stateProvinceCode", "getStateProvinceCode", "setStateProvinceCode", "countryCode", "getCountryCode", "setCountryCode", "countryName", "getCountryName", "setCountryName", "postalCode", "getPostalCode", "setPostalCode", "airportCode", "getAirportCode", "setAirportCode", "supplierType", "getSupplierType", "setSupplierType", "", "hotelStarRating", "F", "getHotelStarRating", "()F", "setHotelStarRating", "(F)V", "hotelStarRatingCssClassName", "getHotelStarRatingCssClassName", "setHotelStarRatingCssClassName", "hotelGuestRating", "getHotelGuestRating", "setHotelGuestRating", "hotelGuestRatingDenominator", "getHotelGuestRatingDenominator", "setHotelGuestRatingDenominator", "totalReviews", "getTotalReviews", "setTotalReviews", "locationDescription", "getLocationDescription", "setLocationDescription", "locationId", "getLocationId", "setLocationId", "Lcom/expedia/bookings/data/hotels/HotelRate;", "lowRateInfo", "Lcom/expedia/bookings/data/hotels/HotelRate;", "getLowRateInfo", "()Lcom/expedia/bookings/data/hotels/HotelRate;", "setLowRateInfo", "(Lcom/expedia/bookings/data/hotels/HotelRate;)V", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "feeType", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "getFeeType", "()Lcom/expedia/bookings/data/hotels/HotelFeeType;", "setFeeType", "(Lcom/expedia/bookings/data/hotels/HotelFeeType;)V", "rateCurrencyCode", "getRateCurrencyCode", "setRateCurrencyCode", "rateCurrencySymbol", "getRateCurrencySymbol", "setRateCurrencySymbol", "roomsLeftAtThisRate", "getRoomsLeftAtThisRate", "setRoomsLeftAtThisRate", "", C20311h.a.f69492b, "D", "getLatitude", "()D", "setLatitude", "(D)V", C20311h.a.f69493c, "getLongitude", "setLongitude", "proximityDistanceInMiles", "getProximityDistanceInMiles", "setProximityDistanceInMiles", "proximityDistanceInKiloMeters", "getProximityDistanceInKiloMeters", "setProximityDistanceInKiloMeters", "largeThumbnailUrl", "getLargeThumbnailUrl", "setLargeThumbnailUrl", "thumbnailUrl", "getThumbnailUrl", "setThumbnailUrl", "fullThumbnailUrl", "getFullThumbnailUrl", "setFullThumbnailUrl", "featuredAmenities", "getFeaturedAmenities", "setFeaturedAmenities", "discountMessage", "getDiscountMessage", "setDiscountMessage", "", "isDiscountRestrictedToCurrentSourceType", "Z", "()Z", "setDiscountRestrictedToCurrentSourceType", "(Z)V", "isSameDayDRR", "setSameDayDRR", "isHotelAvailable", "setHotelAvailable", "isSponsoredListing", "setSponsoredListing", "sponsoredLabel", "getSponsoredLabel", "setSponsoredLabel", "hotelLink", "getHotelLink", "setHotelLink", "hasShownImpression", "getHasShownImpression", "setHasShownImpression", "clickTrackingUrl", "getClickTrackingUrl", "setClickTrackingUrl", "impressionTrackingUrl", "getImpressionTrackingUrl", "setImpressionTrackingUrl", "hasFreeCancellation", "getHasFreeCancellation", "setHasFreeCancellation", "hasFreeBreakfast", "getHasFreeBreakfast", "setHasFreeBreakfast", "noCreditCardRequired", "getNoCreditCardRequired", "setNoCreditCardRequired", "distanceUnit", "getDistanceUnit", "setDistanceUnit", "isVipAccess", "setVipAccess", "isGTTEligible", "setGTTEligible", "isShowEtpChoice", "setShowEtpChoice", "isMemberDeal", "setMemberDeal", "isSoldOut", "setSoldOut", "isPackage", "setPackage", "hotelPid", "getHotelPid", "setHotelPid", "Lcom/expedia/bookings/data/packages/PackageOfferModel;", "packageOfferModel", "Lcom/expedia/bookings/data/packages/PackageOfferModel;", "getPackageOfferModel", "()Lcom/expedia/bookings/data/packages/PackageOfferModel;", "setPackageOfferModel", "(Lcom/expedia/bookings/data/packages/PackageOfferModel;)V", Constants.NEIGHBORHOOD_NAME, "getNeighborhoodName", "setNeighborhoodName", "isCurrentLocationSearch", "setCurrentLocationSearch", "pinnedHeaderTitle", "getPinnedHeaderTitle", "setPinnedHeaderTitle", "legalDisclaimerContents", "getLegalDisclaimerContents", "setLegalDisclaimerContents", "Lcom/expedia/bookings/data/hotels/OfferMessage;", "offerMessages", "getOfferMessages", "setOfferMessages", "legalDisclaimerTitle", "getLegalDisclaimerTitle", "setLegalDisclaimerTitle", "priceSupportingMessage", "getPriceSupportingMessage", "setPriceSupportingMessage", "priceSupportingMessages", "getPriceSupportingMessages", "setPriceSupportingMessages", "Lcom/expedia/bookings/data/hotels/PriceSummary;", "priceSummary", "Lcom/expedia/bookings/data/hotels/PriceSummary;", "getPriceSummary", "()Lcom/expedia/bookings/data/hotels/PriceSummary;", "setPriceSummary", "(Lcom/expedia/bookings/data/hotels/PriceSummary;)V", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", Constants.TRACKING_INFO, "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "getTrackingInfo", "()Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "setTrackingInfo", "(Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;)V", "isHotelPinned", "setHotelPinned", "fallbackImageUrl", "getFallbackImageUrl", "setFallbackImageUrl", "Lcom/expedia/bookings/data/hotels/FooterAction;", "linkAction", "Lcom/expedia/bookings/data/hotels/FooterAction;", "getLinkAction", "()Lcom/expedia/bookings/data/hotels/FooterAction;", "setLinkAction", "(Lcom/expedia/bookings/data/hotels/FooterAction;)V", "linkTitle", "getLinkTitle", "setLinkTitle", "priceMessages", "getPriceMessages", "setPriceMessages", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "saveTripItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "getSaveTripItem", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "setSaveTripItem", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;)V", "", "analyticsExtensions", "Ljava/util/Map;", "getAnalyticsExtensions", "()Ljava/util/Map;", "setAnalyticsExtensions", "(Ljava/util/Map;)V", "Lcom/expedia/bookings/data/hotels/PropertyAmenity;", Constants.HOTEL_FILTER_AMENITIES_KEY, "getAmenities", "setAmenities", "Lke/c2;", Constants.HOTEL_IMAGE_LIST, "getHotelImageList", "setHotelImageList", "isMESOAd", "setMESOAd", "badgeText", "getBadgeText", "setBadgeText", "Lcom/expedia/bookings/data/hotels/ReservationDates;", Constants.RESERVATION_DATES, "Lcom/expedia/bookings/data/hotels/ReservationDates;", "getReservationDates", "()Lcom/expedia/bookings/data/hotels/ReservationDates;", "setReservationDates", "(Lcom/expedia/bookings/data/hotels/ReservationDates;)V", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "getSearchOfferData", "()Lcom/expedia/bookings/data/hotels/SearchOfferData;", "setSearchOfferData", "(Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "Lcom/expedia/bookings/data/hotels/RoomParamsData;", "roomParamsData", "Lcom/expedia/bookings/data/hotels/RoomParamsData;", "getRoomParamsData", "()Lcom/expedia/bookings/data/hotels/RoomParamsData;", "setRoomParamsData", "(Lcom/expedia/bookings/data/hotels/RoomParamsData;)V", "isDistanceUnitInMiles", "getProximityDistance", "proximityDistance", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Hotel {
    private List<PropertyAmenity> amenities;
    private Map<String, ? extends Object> analyticsExtensions;
    private String badgeText;
    private String city;
    private String fallbackImageUrl;
    private List<String> featuredAmenities;
    private List<PropertyEnrichedMessage> featuredMessages;
    private HotelFeeType feeType;
    private String fullThumbnailUrl;
    private boolean hasFreeBreakfast;
    private boolean hasFreeCancellation;
    private transient boolean hasShownImpression;
    private float hotelGuestRating;
    private List<ke.Image> hotelImageList;
    private String hotelLink;
    private String hotelPid;
    private float hotelStarRating;
    private boolean isCurrentLocationSearch;
    private boolean isDiscountRestrictedToCurrentSourceType;
    private boolean isGTTEligible;
    private transient boolean isHotelPinned;
    private boolean isMESOAd;
    private boolean isMemberDeal;
    private boolean isPackage;
    private boolean isSameDayDRR;
    private boolean isShowEtpChoice;
    private boolean isSoldOut;
    private boolean isSponsoredListing;
    private boolean isVipAccess;
    private String largeThumbnailUrl;
    private double latitude;
    private List<String> legalDisclaimerContents;
    private String legalDisclaimerTitle;
    private FooterAction linkAction;
    private String linkTitle;
    private String locationDescription;
    private String locationId;
    private double longitude;
    private HotelRate lowRateInfo;
    private String neighborhoodName;
    private boolean noCreditCardRequired;
    private List<OfferMessage> offerMessages;
    private PackageOfferModel packageOfferModel;
    private String pinnedHeaderTitle;
    private List<String> priceMessages;
    private PriceSummary priceSummary;
    private String priceSupportingMessage;
    private List<String> priceSupportingMessages;
    private PropertyBadge primaryBadge;
    private double proximityDistanceInKiloMeters;
    private double proximityDistanceInMiles;
    private String rateCurrencyCode;
    private String rateCurrencySymbol;
    private ReservationDates reservationDates;
    private RoomParamsData roomParamsData;
    private int roomsLeftAtThisRate;
    private SDUITripsSaveItem saveTripItem;
    private SearchOfferData searchOfferData;
    private PropertyBadge secondaryBadge;
    private int sortIndex;
    private String sponsoredLabel;
    private String stateProvinceCode;
    private String thumbnailUrl;
    private int totalReviews;
    private HotelTrackingInfo trackingInfo;

    @NotNull
    private String hotelId = "";

    @NotNull
    private String localizedName = "";

    @NotNull
    private String address = "";

    @NotNull
    private String countryCode = "";

    @NotNull
    private String countryName = "";

    @NotNull
    private String postalCode = "";

    @NotNull
    private String airportCode = "";

    @NotNull
    private String supplierType = "";

    @NotNull
    private String hotelStarRatingCssClassName = "";
    private int hotelGuestRatingDenominator = 5;

    @NotNull
    private String discountMessage = "";
    private boolean isHotelAvailable = true;

    @NotNull
    private String clickTrackingUrl = "";

    @NotNull
    private String impressionTrackingUrl = "";

    @NotNull
    private String distanceUnit = "";

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getAirportCode() {
        return this.airportCode;
    }

    public final List<PropertyAmenity> getAmenities() {
        return this.amenities;
    }

    public final Map<String, Object> getAnalyticsExtensions() {
        return this.analyticsExtensions;
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getClickTrackingUrl() {
        return this.clickTrackingUrl;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getCountryName() {
        return this.countryName;
    }

    @NotNull
    public final String getDiscountMessage() {
        return this.discountMessage;
    }

    @NotNull
    public final String getDistanceUnit() {
        return this.distanceUnit;
    }

    public final String getFallbackImageUrl() {
        return this.fallbackImageUrl;
    }

    public final List<String> getFeaturedAmenities() {
        return this.featuredAmenities;
    }

    public final List<PropertyEnrichedMessage> getFeaturedMessages() {
        return this.featuredMessages;
    }

    public final HotelFeeType getFeeType() {
        return this.feeType;
    }

    public final String getFullThumbnailUrl() {
        return this.fullThumbnailUrl;
    }

    public final boolean getHasFreeBreakfast() {
        return this.hasFreeBreakfast;
    }

    public final boolean getHasFreeCancellation() {
        return this.hasFreeCancellation;
    }

    public final boolean getHasShownImpression() {
        return this.hasShownImpression;
    }

    public final float getHotelGuestRating() {
        return this.hotelGuestRating;
    }

    public final int getHotelGuestRatingDenominator() {
        return this.hotelGuestRatingDenominator;
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    public final List<ke.Image> getHotelImageList() {
        return this.hotelImageList;
    }

    public final String getHotelLink() {
        return this.hotelLink;
    }

    public final String getHotelPid() {
        return this.hotelPid;
    }

    public final float getHotelStarRating() {
        return this.hotelStarRating;
    }

    @NotNull
    public final String getHotelStarRatingCssClassName() {
        return this.hotelStarRatingCssClassName;
    }

    @NotNull
    public final String getImpressionTrackingUrl() {
        return this.impressionTrackingUrl;
    }

    public final String getLargeThumbnailUrl() {
        return this.largeThumbnailUrl;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final List<String> getLegalDisclaimerContents() {
        return this.legalDisclaimerContents;
    }

    public final String getLegalDisclaimerTitle() {
        return this.legalDisclaimerTitle;
    }

    public final FooterAction getLinkAction() {
        return this.linkAction;
    }

    public final String getLinkTitle() {
        return this.linkTitle;
    }

    @NotNull
    public final String getLocalizedName() {
        return this.localizedName;
    }

    public final String getLocationDescription() {
        return this.locationDescription;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final HotelRate getLowRateInfo() {
        return this.lowRateInfo;
    }

    public final String getNeighborhoodName() {
        return this.neighborhoodName;
    }

    public final boolean getNoCreditCardRequired() {
        return this.noCreditCardRequired;
    }

    public final List<OfferMessage> getOfferMessages() {
        return this.offerMessages;
    }

    public final PackageOfferModel getPackageOfferModel() {
        return this.packageOfferModel;
    }

    public final String getPinnedHeaderTitle() {
        return this.pinnedHeaderTitle;
    }

    @NotNull
    public final String getPostalCode() {
        return this.postalCode;
    }

    public final List<String> getPriceMessages() {
        return this.priceMessages;
    }

    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    public final String getPriceSupportingMessage() {
        return this.priceSupportingMessage;
    }

    public final List<String> getPriceSupportingMessages() {
        return this.priceSupportingMessages;
    }

    public final PropertyBadge getPrimaryBadge() {
        return this.primaryBadge;
    }

    public final double getProximityDistance() {
        return isDistanceUnitInMiles() ? this.proximityDistanceInMiles : this.proximityDistanceInKiloMeters;
    }

    public final double getProximityDistanceInKiloMeters() {
        return this.proximityDistanceInKiloMeters;
    }

    public final double getProximityDistanceInMiles() {
        return this.proximityDistanceInMiles;
    }

    public final String getRateCurrencyCode() {
        return this.rateCurrencyCode;
    }

    public final String getRateCurrencySymbol() {
        return this.rateCurrencySymbol;
    }

    public final ReservationDates getReservationDates() {
        return this.reservationDates;
    }

    public final RoomParamsData getRoomParamsData() {
        return this.roomParamsData;
    }

    public final int getRoomsLeftAtThisRate() {
        return this.roomsLeftAtThisRate;
    }

    public final SDUITripsSaveItem getSaveTripItem() {
        return this.saveTripItem;
    }

    public final SearchOfferData getSearchOfferData() {
        return this.searchOfferData;
    }

    public final PropertyBadge getSecondaryBadge() {
        return this.secondaryBadge;
    }

    public final int getSortIndex() {
        return this.sortIndex;
    }

    public final String getSponsoredLabel() {
        return this.sponsoredLabel;
    }

    public final String getStateProvinceCode() {
        return this.stateProvinceCode;
    }

    @NotNull
    public final String getSupplierType() {
        return this.supplierType;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final int getTotalReviews() {
        return this.totalReviews;
    }

    public final HotelTrackingInfo getTrackingInfo() {
        return this.trackingInfo;
    }

    /* renamed from: isCurrentLocationSearch, reason: from getter */
    public final boolean getIsCurrentLocationSearch() {
        return this.isCurrentLocationSearch;
    }

    /* renamed from: isDiscountRestrictedToCurrentSourceType, reason: from getter */
    public final boolean getIsDiscountRestrictedToCurrentSourceType() {
        return this.isDiscountRestrictedToCurrentSourceType;
    }

    public final boolean isDistanceUnitInMiles() {
        return Intrinsics.m123810e("Miles", this.distanceUnit);
    }

    /* renamed from: isGTTEligible, reason: from getter */
    public final boolean getIsGTTEligible() {
        return this.isGTTEligible;
    }

    /* renamed from: isHotelAvailable, reason: from getter */
    public final boolean getIsHotelAvailable() {
        return this.isHotelAvailable;
    }

    /* renamed from: isHotelPinned, reason: from getter */
    public final boolean getIsHotelPinned() {
        return this.isHotelPinned;
    }

    /* renamed from: isMESOAd, reason: from getter */
    public final boolean getIsMESOAd() {
        return this.isMESOAd;
    }

    /* renamed from: isMemberDeal, reason: from getter */
    public final boolean getIsMemberDeal() {
        return this.isMemberDeal;
    }

    /* renamed from: isPackage, reason: from getter */
    public final boolean getIsPackage() {
        return this.isPackage;
    }

    /* renamed from: isSameDayDRR, reason: from getter */
    public final boolean getIsSameDayDRR() {
        return this.isSameDayDRR;
    }

    /* renamed from: isShowEtpChoice, reason: from getter */
    public final boolean getIsShowEtpChoice() {
        return this.isShowEtpChoice;
    }

    /* renamed from: isSoldOut, reason: from getter */
    public final boolean getIsSoldOut() {
        return this.isSoldOut;
    }

    /* renamed from: isSponsoredListing, reason: from getter */
    public final boolean getIsSponsoredListing() {
        return this.isSponsoredListing;
    }

    /* renamed from: isVipAccess, reason: from getter */
    public final boolean getIsVipAccess() {
        return this.isVipAccess;
    }

    public final void setAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.address = str;
    }

    public final void setAirportCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.airportCode = str;
    }

    public final void setAmenities(List<PropertyAmenity> list) {
        this.amenities = list;
    }

    public final void setAnalyticsExtensions(Map<String, ? extends Object> map) {
        this.analyticsExtensions = map;
    }

    public final void setBadgeText(String str) {
        this.badgeText = str;
    }

    public final void setCity(String str) {
        this.city = str;
    }

    public final void setClickTrackingUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickTrackingUrl = str;
    }

    public final void setCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setCountryName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryName = str;
    }

    public final void setCurrentLocationSearch(boolean z14) {
        this.isCurrentLocationSearch = z14;
    }

    public final void setDiscountMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.discountMessage = str;
    }

    public final void setDiscountRestrictedToCurrentSourceType(boolean z14) {
        this.isDiscountRestrictedToCurrentSourceType = z14;
    }

    public final void setDistanceUnit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distanceUnit = str;
    }

    public final void setFallbackImageUrl(String str) {
        this.fallbackImageUrl = str;
    }

    public final void setFeaturedAmenities(List<String> list) {
        this.featuredAmenities = list;
    }

    public final void setFeaturedMessages(List<PropertyEnrichedMessage> list) {
        this.featuredMessages = list;
    }

    public final void setFeeType(HotelFeeType hotelFeeType) {
        this.feeType = hotelFeeType;
    }

    public final void setFullThumbnailUrl(String str) {
        this.fullThumbnailUrl = str;
    }

    public final void setGTTEligible(boolean z14) {
        this.isGTTEligible = z14;
    }

    public final void setHasFreeBreakfast(boolean z14) {
        this.hasFreeBreakfast = z14;
    }

    public final void setHasFreeCancellation(boolean z14) {
        this.hasFreeCancellation = z14;
    }

    public final void setHasShownImpression(boolean z14) {
        this.hasShownImpression = z14;
    }

    public final void setHotelAvailable(boolean z14) {
        this.isHotelAvailable = z14;
    }

    public final void setHotelGuestRating(float f14) {
        this.hotelGuestRating = f14;
    }

    public final void setHotelGuestRatingDenominator(int i14) {
        this.hotelGuestRatingDenominator = i14;
    }

    public final void setHotelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hotelId = str;
    }

    public final void setHotelImageList(List<ke.Image> list) {
        this.hotelImageList = list;
    }

    public final void setHotelLink(String str) {
        this.hotelLink = str;
    }

    public final void setHotelPid(String str) {
        this.hotelPid = str;
    }

    public final void setHotelPinned(boolean z14) {
        this.isHotelPinned = z14;
    }

    public final void setHotelStarRating(float f14) {
        this.hotelStarRating = f14;
    }

    public final void setHotelStarRatingCssClassName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hotelStarRatingCssClassName = str;
    }

    public final void setImpressionTrackingUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.impressionTrackingUrl = str;
    }

    public final void setLargeThumbnailUrl(String str) {
        this.largeThumbnailUrl = str;
    }

    public final void setLatitude(double d14) {
        this.latitude = d14;
    }

    public final void setLegalDisclaimerContents(List<String> list) {
        this.legalDisclaimerContents = list;
    }

    public final void setLegalDisclaimerTitle(String str) {
        this.legalDisclaimerTitle = str;
    }

    public final void setLinkAction(FooterAction footerAction) {
        this.linkAction = footerAction;
    }

    public final void setLinkTitle(String str) {
        this.linkTitle = str;
    }

    public final void setLocalizedName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localizedName = str;
    }

    public final void setLocationDescription(String str) {
        this.locationDescription = str;
    }

    public final void setLocationId(String str) {
        this.locationId = str;
    }

    public final void setLongitude(double d14) {
        this.longitude = d14;
    }

    public final void setLowRateInfo(HotelRate hotelRate) {
        this.lowRateInfo = hotelRate;
    }

    public final void setMESOAd(boolean z14) {
        this.isMESOAd = z14;
    }

    public final void setMemberDeal(boolean z14) {
        this.isMemberDeal = z14;
    }

    public final void setNeighborhoodName(String str) {
        this.neighborhoodName = str;
    }

    public final void setNoCreditCardRequired(boolean z14) {
        this.noCreditCardRequired = z14;
    }

    public final void setOfferMessages(List<OfferMessage> list) {
        this.offerMessages = list;
    }

    public final void setPackage(boolean z14) {
        this.isPackage = z14;
    }

    public final void setPackageOfferModel(PackageOfferModel packageOfferModel) {
        this.packageOfferModel = packageOfferModel;
    }

    public final void setPinnedHeaderTitle(String str) {
        this.pinnedHeaderTitle = str;
    }

    public final void setPostalCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.postalCode = str;
    }

    public final void setPriceMessages(List<String> list) {
        this.priceMessages = list;
    }

    public final void setPriceSummary(PriceSummary priceSummary) {
        this.priceSummary = priceSummary;
    }

    public final void setPriceSupportingMessage(String str) {
        this.priceSupportingMessage = str;
    }

    public final void setPriceSupportingMessages(List<String> list) {
        this.priceSupportingMessages = list;
    }

    public final void setPrimaryBadge(PropertyBadge propertyBadge) {
        this.primaryBadge = propertyBadge;
    }

    public final void setProximityDistanceInKiloMeters(double d14) {
        this.proximityDistanceInKiloMeters = d14;
    }

    public final void setProximityDistanceInMiles(double d14) {
        this.proximityDistanceInMiles = d14;
    }

    public final void setRateCurrencyCode(String str) {
        this.rateCurrencyCode = str;
    }

    public final void setRateCurrencySymbol(String str) {
        this.rateCurrencySymbol = str;
    }

    public final void setReservationDates(ReservationDates reservationDates) {
        this.reservationDates = reservationDates;
    }

    public final void setRoomParamsData(RoomParamsData roomParamsData) {
        this.roomParamsData = roomParamsData;
    }

    public final void setRoomsLeftAtThisRate(int i14) {
        this.roomsLeftAtThisRate = i14;
    }

    public final void setSameDayDRR(boolean z14) {
        this.isSameDayDRR = z14;
    }

    public final void setSaveTripItem(SDUITripsSaveItem sDUITripsSaveItem) {
        this.saveTripItem = sDUITripsSaveItem;
    }

    public final void setSearchOfferData(SearchOfferData searchOfferData) {
        this.searchOfferData = searchOfferData;
    }

    public final void setSecondaryBadge(PropertyBadge propertyBadge) {
        this.secondaryBadge = propertyBadge;
    }

    public final void setShowEtpChoice(boolean z14) {
        this.isShowEtpChoice = z14;
    }

    public final void setSoldOut(boolean z14) {
        this.isSoldOut = z14;
    }

    public final void setSortIndex(int i14) {
        this.sortIndex = i14;
    }

    public final void setSponsoredLabel(String str) {
        this.sponsoredLabel = str;
    }

    public final void setSponsoredListing(boolean z14) {
        this.isSponsoredListing = z14;
    }

    public final void setStateProvinceCode(String str) {
        this.stateProvinceCode = str;
    }

    public final void setSupplierType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.supplierType = str;
    }

    public final void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public final void setTotalReviews(int i14) {
        this.totalReviews = i14;
    }

    public final void setTrackingInfo(HotelTrackingInfo hotelTrackingInfo) {
        this.trackingInfo = hotelTrackingInfo;
    }

    public final void setVipAccess(boolean z14) {
        this.isVipAccess = z14;
    }
}
