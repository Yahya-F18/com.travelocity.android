package com.expedia.cars.data.details;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p579rl.CarDetailQuery;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b=\b\u0087\b\u0018\u00002\u00020\u0001Bá\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0002\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\b\u0010+\u001a\u0004\u0018\u00010\f\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u0010.\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\b\u00109\u001a\u0004\u0018\u000108\u0012\b\u0010;\u001a\u0004\u0018\u00010:\u0012\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0010\u0010L\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bN\u0010KJ\u0012\u0010O\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bO\u0010KJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\bP\u0010IJ\u0010\u0010Q\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0018\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bU\u0010AJ\u0018\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u0010AJ\u0012\u0010W\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\bW\u0010XJ\u0012\u0010Y\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bY\u0010KJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020 HÆ\u0003¢\u0006\u0004\b\\\u0010]J\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u0010AJ\u0010\u0010_\u001a\u00020#HÆ\u0003¢\u0006\u0004\b_\u0010`J\u0010\u0010a\u001a\u00020%HÆ\u0003¢\u0006\u0004\ba\u0010bJ\u0012\u0010c\u001a\u0004\u0018\u00010'HÆ\u0003¢\u0006\u0004\bc\u0010dJ\u0012\u0010e\u001a\u0004\u0018\u00010)HÆ\u0003¢\u0006\u0004\be\u0010fJ\u0012\u0010g\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bg\u0010KJ\u0012\u0010h\u001a\u0004\u0018\u00010,HÆ\u0003¢\u0006\u0004\bh\u0010iJ\u0012\u0010j\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\bj\u0010XJ\u0012\u0010k\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\bk\u0010IJ\u0010\u0010l\u001a\u000200HÆ\u0003¢\u0006\u0004\bl\u0010mJ\u0010\u0010n\u001a\u000202HÆ\u0003¢\u0006\u0004\bn\u0010oJ\u0012\u0010p\u001a\u0004\u0018\u000104HÆ\u0003¢\u0006\u0004\bp\u0010qJ\u0012\u0010r\u001a\u0004\u0018\u000106HÆ\u0003¢\u0006\u0004\br\u0010sJ\u0012\u0010t\u001a\u0004\u0018\u000108HÆ\u0003¢\u0006\u0004\bt\u0010uJ\u0012\u0010v\u001a\u0004\u0018\u00010:HÆ\u0003¢\u0006\u0004\bv\u0010wJ\u0012\u0010x\u001a\u0004\u0018\u00010<HÆ\u0003¢\u0006\u0004\bx\u0010yJ®\u0003\u0010z\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00022\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<HÆ\u0001¢\u0006\u0004\bz\u0010{J\u0010\u0010|\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b|\u0010GJ\u0010\u0010~\u001a\u00020}HÖ\u0001¢\u0006\u0004\b~\u0010\u007fJ\u001f\u0010\u0082\u0001\u001a\u00030\u0081\u00012\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\u000e\n\u0005\b\u0004\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010AR\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\u000e\n\u0005\b\u0006\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010CR\u001b\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\b\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010ER\u001b\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\u000e\n\u0005\b\n\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010GR\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u000e\n\u0005\b\u000b\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010IR\u001b\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b\r\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u0010KR\u0019\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000e\n\u0005\b\u000f\u0010\u0090\u0001\u001a\u0005\b\u0091\u0001\u0010MR\u001b\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b\u0010\u0010\u008e\u0001\u001a\u0005\b\u0092\u0001\u0010KR\u001b\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b\u0011\u0010\u008e\u0001\u001a\u0005\b\u0093\u0001\u0010KR\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u000e\n\u0005\b\u0012\u0010\u008c\u0001\u001a\u0005\b\u0094\u0001\u0010IR\u0019\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0014\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010RR\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\u000e\n\u0005\b\u0016\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010TR!\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010\u0084\u0001\u001a\u0005\b\u0099\u0001\u0010AR!\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010\u0084\u0001\u001a\u0005\b\u009a\u0001\u0010AR\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\u000e\n\u0005\b\u001c\u0010\u009b\u0001\u001a\u0005\b\u009c\u0001\u0010XR\u001b\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010\u008e\u0001\u001a\u0005\b\u009d\u0001\u0010KR\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010[R\u0019\u0010!\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b!\u0010 \u0001\u001a\u0005\b¡\u0001\u0010]R\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\"\u0010\u0084\u0001\u001a\u0005\b¢\u0001\u0010AR\u0019\u0010$\u001a\u00020#8\u0006¢\u0006\u000e\n\u0005\b$\u0010£\u0001\u001a\u0005\b¤\u0001\u0010`R\u0019\u0010&\u001a\u00020%8\u0006¢\u0006\u000e\n\u0005\b&\u0010¥\u0001\u001a\u0005\b¦\u0001\u0010bR\u001b\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\u000e\n\u0005\b(\u0010§\u0001\u001a\u0005\b¨\u0001\u0010dR\u001b\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\u000e\n\u0005\b*\u0010©\u0001\u001a\u0005\bª\u0001\u0010fR\u001b\u0010+\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b+\u0010\u008e\u0001\u001a\u0005\b«\u0001\u0010KR\u001b\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\u000e\n\u0005\b-\u0010¬\u0001\u001a\u0005\b\u00ad\u0001\u0010iR\u001b\u0010.\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\u000e\n\u0005\b.\u0010\u009b\u0001\u001a\u0005\b®\u0001\u0010XR\u001b\u0010/\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u000e\n\u0005\b/\u0010\u008c\u0001\u001a\u0005\b¯\u0001\u0010IR\u0019\u00101\u001a\u0002008\u0006¢\u0006\u000e\n\u0005\b1\u0010°\u0001\u001a\u0005\b±\u0001\u0010mR\u0019\u00103\u001a\u0002028\u0006¢\u0006\u000e\n\u0005\b3\u0010²\u0001\u001a\u0005\b³\u0001\u0010oR\u001b\u00105\u001a\u0004\u0018\u0001048\u0006¢\u0006\u000e\n\u0005\b5\u0010´\u0001\u001a\u0005\bµ\u0001\u0010qR\u001b\u00107\u001a\u0004\u0018\u0001068\u0006¢\u0006\u000e\n\u0005\b7\u0010¶\u0001\u001a\u0005\b·\u0001\u0010sR\u001b\u00109\u001a\u0004\u0018\u0001088\u0006¢\u0006\u000e\n\u0005\b9\u0010¸\u0001\u001a\u0005\b¹\u0001\u0010uR\u001b\u0010;\u001a\u0004\u0018\u00010:8\u0006¢\u0006\u000e\n\u0005\b;\u0010º\u0001\u001a\u0005\b»\u0001\u0010wR\u001b\u0010=\u001a\u0004\u0018\u00010<8\u0006¢\u0006\u000e\n\u0005\b=\u0010¼\u0001\u001a\u0005\b½\u0001\u0010y¨\u0006¾\u0001"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarDetails;", "", "", "Lcom/expedia/cars/data/details/ActionableConfidenceMessage;", "actionableConfidenceMessages", "Lcom/expedia/cars/data/details/AdditionalBenefits;", "additionalBenefits", "Lcom/expedia/cars/data/details/AvailableAccessories;", "availableAccessories", "", CarConstants.CAR_OFFER_TOKEN, "carSearchLink", "Lcom/expedia/cars/data/details/CarMessagingCard;", "deal", "Lcom/expedia/cars/data/details/DetailSummary;", "detailSummary", "dropOffCharge", "easeCancel", "enhancedCleanlinessInfo", "Lcom/expedia/cars/data/details/ImportantInfo;", "importantInfo", "Lcom/expedia/cars/data/details/InclusionDetails;", "inclusionsDetail", "Lcom/expedia/cars/data/details/CarPhrase;", "loyaltyInfo", "Lcom/expedia/cars/data/details/OfferBadge;", "offerBadges", "Lcom/expedia/cars/data/details/TitleSubInfo;", "onlineCheckInInfo", "priceAlert", "Lcom/expedia/cars/data/details/PriceDetails;", "priceDetails", "Lcom/expedia/cars/data/details/PriceSummary;", "priceSummary", "promotions", "Lcom/expedia/cars/data/details/RentalLocations;", "rentalLocations", "Lcom/expedia/cars/data/details/TripsSaveItemWrapper;", "tripsSaveItemWrapper", "Lcom/expedia/cars/data/details/RentalProtectionInfo;", "rentalProtectionInfo", "Lcom/expedia/cars/data/details/ReviewsSummary;", "reviewsSummary", "saleUnlocked", "Lcom/expedia/cars/data/details/ShareFeedbackAction;", "shareFeedbackAction", "skipTheCounterInfo", "telesales", "Lcom/expedia/cars/data/details/VariantsSummary;", "variantsSummary", "Lcom/expedia/cars/data/details/Vehicle;", "vehicle", "Lcom/expedia/cars/data/details/Vendor;", OTUXParamsKeys.OT_UX_VENDOR, "Lcom/expedia/cars/data/details/OneKeyDetails;", "oneKeyDetails", "Lrl/a$z;", "directFeedbackListing", "Lcom/expedia/cars/data/details/CarActionableItem;", "reserveAction", "Lrl/a$n1;", "paymentReassuranceMessage", "<init>", "(Ljava/util/List;Lcom/expedia/cars/data/details/AdditionalBenefits;Lcom/expedia/cars/data/details/AvailableAccessories;Ljava/lang/String;Ljava/lang/Object;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/DetailSummary;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/CarMessagingCard;Ljava/lang/Object;Lcom/expedia/cars/data/details/ImportantInfo;Lcom/expedia/cars/data/details/InclusionDetails;Ljava/util/List;Ljava/util/List;Lcom/expedia/cars/data/details/TitleSubInfo;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/PriceDetails;Lcom/expedia/cars/data/details/PriceSummary;Ljava/util/List;Lcom/expedia/cars/data/details/RentalLocations;Lcom/expedia/cars/data/details/TripsSaveItemWrapper;Lcom/expedia/cars/data/details/RentalProtectionInfo;Lcom/expedia/cars/data/details/ReviewsSummary;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/ShareFeedbackAction;Lcom/expedia/cars/data/details/TitleSubInfo;Ljava/lang/Object;Lcom/expedia/cars/data/details/VariantsSummary;Lcom/expedia/cars/data/details/Vehicle;Lcom/expedia/cars/data/details/Vendor;Lcom/expedia/cars/data/details/OneKeyDetails;Lrl/a$z;Lcom/expedia/cars/data/details/CarActionableItem;Lrl/a$n1;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/cars/data/details/AdditionalBenefits;", "component3", "()Lcom/expedia/cars/data/details/AvailableAccessories;", "component4", "()Ljava/lang/String;", "component5", "()Ljava/lang/Object;", "component6", "()Lcom/expedia/cars/data/details/CarMessagingCard;", "component7", "()Lcom/expedia/cars/data/details/DetailSummary;", "component8", "component9", "component10", "component11", "()Lcom/expedia/cars/data/details/ImportantInfo;", "component12", "()Lcom/expedia/cars/data/details/InclusionDetails;", "component13", "component14", "component15", "()Lcom/expedia/cars/data/details/TitleSubInfo;", "component16", "component17", "()Lcom/expedia/cars/data/details/PriceDetails;", "component18", "()Lcom/expedia/cars/data/details/PriceSummary;", "component19", "component20", "()Lcom/expedia/cars/data/details/RentalLocations;", "component21", "()Lcom/expedia/cars/data/details/TripsSaveItemWrapper;", "component22", "()Lcom/expedia/cars/data/details/RentalProtectionInfo;", "component23", "()Lcom/expedia/cars/data/details/ReviewsSummary;", "component24", "component25", "()Lcom/expedia/cars/data/details/ShareFeedbackAction;", "component26", "component27", "component28", "()Lcom/expedia/cars/data/details/VariantsSummary;", "component29", "()Lcom/expedia/cars/data/details/Vehicle;", "component30", "()Lcom/expedia/cars/data/details/Vendor;", "component31", "()Lcom/expedia/cars/data/details/OneKeyDetails;", "component32", "()Lrl/a$z;", "component33", "()Lcom/expedia/cars/data/details/CarActionableItem;", "component34", "()Lrl/a$n1;", "copy", "(Ljava/util/List;Lcom/expedia/cars/data/details/AdditionalBenefits;Lcom/expedia/cars/data/details/AvailableAccessories;Ljava/lang/String;Ljava/lang/Object;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/DetailSummary;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/CarMessagingCard;Ljava/lang/Object;Lcom/expedia/cars/data/details/ImportantInfo;Lcom/expedia/cars/data/details/InclusionDetails;Ljava/util/List;Ljava/util/List;Lcom/expedia/cars/data/details/TitleSubInfo;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/PriceDetails;Lcom/expedia/cars/data/details/PriceSummary;Ljava/util/List;Lcom/expedia/cars/data/details/RentalLocations;Lcom/expedia/cars/data/details/TripsSaveItemWrapper;Lcom/expedia/cars/data/details/RentalProtectionInfo;Lcom/expedia/cars/data/details/ReviewsSummary;Lcom/expedia/cars/data/details/CarMessagingCard;Lcom/expedia/cars/data/details/ShareFeedbackAction;Lcom/expedia/cars/data/details/TitleSubInfo;Ljava/lang/Object;Lcom/expedia/cars/data/details/VariantsSummary;Lcom/expedia/cars/data/details/Vehicle;Lcom/expedia/cars/data/details/Vendor;Lcom/expedia/cars/data/details/OneKeyDetails;Lrl/a$z;Lcom/expedia/cars/data/details/CarActionableItem;Lrl/a$n1;)Lcom/expedia/cars/data/details/CarDetails;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getActionableConfidenceMessages", "Lcom/expedia/cars/data/details/AdditionalBenefits;", "getAdditionalBenefits", "Lcom/expedia/cars/data/details/AvailableAccessories;", "getAvailableAccessories", "Ljava/lang/String;", "getCarOfferToken", "Ljava/lang/Object;", "getCarSearchLink", "Lcom/expedia/cars/data/details/CarMessagingCard;", "getDeal", "Lcom/expedia/cars/data/details/DetailSummary;", "getDetailSummary", "getDropOffCharge", "getEaseCancel", "getEnhancedCleanlinessInfo", "Lcom/expedia/cars/data/details/ImportantInfo;", "getImportantInfo", "Lcom/expedia/cars/data/details/InclusionDetails;", "getInclusionsDetail", "getLoyaltyInfo", "getOfferBadges", "Lcom/expedia/cars/data/details/TitleSubInfo;", "getOnlineCheckInInfo", "getPriceAlert", "Lcom/expedia/cars/data/details/PriceDetails;", "getPriceDetails", "Lcom/expedia/cars/data/details/PriceSummary;", "getPriceSummary", "getPromotions", "Lcom/expedia/cars/data/details/RentalLocations;", "getRentalLocations", "Lcom/expedia/cars/data/details/TripsSaveItemWrapper;", "getTripsSaveItemWrapper", "Lcom/expedia/cars/data/details/RentalProtectionInfo;", "getRentalProtectionInfo", "Lcom/expedia/cars/data/details/ReviewsSummary;", "getReviewsSummary", "getSaleUnlocked", "Lcom/expedia/cars/data/details/ShareFeedbackAction;", "getShareFeedbackAction", "getSkipTheCounterInfo", "getTelesales", "Lcom/expedia/cars/data/details/VariantsSummary;", "getVariantsSummary", "Lcom/expedia/cars/data/details/Vehicle;", "getVehicle", "Lcom/expedia/cars/data/details/Vendor;", "getVendor", "Lcom/expedia/cars/data/details/OneKeyDetails;", "getOneKeyDetails", "Lrl/a$z;", "getDirectFeedbackListing", "Lcom/expedia/cars/data/details/CarActionableItem;", "getReserveAction", "Lrl/a$n1;", "getPaymentReassuranceMessage", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarDetails {
    public static final int $stable = 8;

    @NotNull
    private final List<ActionableConfidenceMessage> actionableConfidenceMessages;
    private final AdditionalBenefits additionalBenefits;
    private final AvailableAccessories availableAccessories;
    private final String carOfferToken;
    private final Object carSearchLink;
    private final CarMessagingCard deal;

    @NotNull
    private final DetailSummary detailSummary;
    private final CarDetailQuery.DirectFeedbackListing directFeedbackListing;
    private final CarMessagingCard dropOffCharge;
    private final CarMessagingCard easeCancel;
    private final Object enhancedCleanlinessInfo;

    @NotNull
    private final ImportantInfo importantInfo;
    private final InclusionDetails inclusionsDetail;
    private final List<CarPhrase> loyaltyInfo;
    private final List<OfferBadge> offerBadges;
    private final OneKeyDetails oneKeyDetails;
    private final TitleSubInfo onlineCheckInInfo;
    private final CarDetailQuery.PaymentReassuranceMessage paymentReassuranceMessage;
    private final CarMessagingCard priceAlert;
    private final PriceDetails priceDetails;

    @NotNull
    private final PriceSummary priceSummary;

    @NotNull
    private final List<Object> promotions;

    @NotNull
    private final RentalLocations rentalLocations;
    private final RentalProtectionInfo rentalProtectionInfo;
    private final CarActionableItem reserveAction;
    private final ReviewsSummary reviewsSummary;
    private final CarMessagingCard saleUnlocked;
    private final ShareFeedbackAction shareFeedbackAction;
    private final TitleSubInfo skipTheCounterInfo;
    private final Object telesales;

    @NotNull
    private final TripsSaveItemWrapper tripsSaveItemWrapper;

    @NotNull
    private final VariantsSummary variantsSummary;

    @NotNull
    private final Vehicle vehicle;
    private final Vendor vendor;

    public CarDetails(@NotNull List<ActionableConfidenceMessage> actionableConfidenceMessages, AdditionalBenefits additionalBenefits, AvailableAccessories availableAccessories, String str, Object obj, CarMessagingCard carMessagingCard, @NotNull DetailSummary detailSummary, CarMessagingCard carMessagingCard2, CarMessagingCard carMessagingCard3, Object obj2, @NotNull ImportantInfo importantInfo, InclusionDetails inclusionDetails, List<CarPhrase> list, List<OfferBadge> list2, TitleSubInfo titleSubInfo, CarMessagingCard carMessagingCard4, PriceDetails priceDetails, @NotNull PriceSummary priceSummary, @NotNull List<? extends Object> promotions, @NotNull RentalLocations rentalLocations, @NotNull TripsSaveItemWrapper tripsSaveItemWrapper, RentalProtectionInfo rentalProtectionInfo, ReviewsSummary reviewsSummary, CarMessagingCard carMessagingCard5, ShareFeedbackAction shareFeedbackAction, TitleSubInfo titleSubInfo2, Object obj3, @NotNull VariantsSummary variantsSummary, @NotNull Vehicle vehicle, Vendor vendor, OneKeyDetails oneKeyDetails, CarDetailQuery.DirectFeedbackListing zVar, CarActionableItem carActionableItem, CarDetailQuery.PaymentReassuranceMessage n1Var) {
        Intrinsics.checkNotNullParameter(actionableConfidenceMessages, "actionableConfidenceMessages");
        Intrinsics.checkNotNullParameter(detailSummary, "detailSummary");
        Intrinsics.checkNotNullParameter(importantInfo, "importantInfo");
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        Intrinsics.checkNotNullParameter(rentalLocations, "rentalLocations");
        Intrinsics.checkNotNullParameter(tripsSaveItemWrapper, "tripsSaveItemWrapper");
        Intrinsics.checkNotNullParameter(variantsSummary, "variantsSummary");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        this.actionableConfidenceMessages = actionableConfidenceMessages;
        this.additionalBenefits = additionalBenefits;
        this.availableAccessories = availableAccessories;
        this.carOfferToken = str;
        this.carSearchLink = obj;
        this.deal = carMessagingCard;
        this.detailSummary = detailSummary;
        this.dropOffCharge = carMessagingCard2;
        this.easeCancel = carMessagingCard3;
        this.enhancedCleanlinessInfo = obj2;
        this.importantInfo = importantInfo;
        this.inclusionsDetail = inclusionDetails;
        this.loyaltyInfo = list;
        this.offerBadges = list2;
        this.onlineCheckInInfo = titleSubInfo;
        this.priceAlert = carMessagingCard4;
        this.priceDetails = priceDetails;
        this.priceSummary = priceSummary;
        this.promotions = promotions;
        this.rentalLocations = rentalLocations;
        this.tripsSaveItemWrapper = tripsSaveItemWrapper;
        this.rentalProtectionInfo = rentalProtectionInfo;
        this.reviewsSummary = reviewsSummary;
        this.saleUnlocked = carMessagingCard5;
        this.shareFeedbackAction = shareFeedbackAction;
        this.skipTheCounterInfo = titleSubInfo2;
        this.telesales = obj3;
        this.variantsSummary = variantsSummary;
        this.vehicle = vehicle;
        this.vendor = vendor;
        this.oneKeyDetails = oneKeyDetails;
        this.directFeedbackListing = zVar;
        this.reserveAction = carActionableItem;
        this.paymentReassuranceMessage = n1Var;
    }

    public static /* synthetic */ CarDetails copy$default(CarDetails carDetails, List list, AdditionalBenefits additionalBenefits, AvailableAccessories availableAccessories, String str, Object obj, CarMessagingCard carMessagingCard, DetailSummary detailSummary, CarMessagingCard carMessagingCard2, CarMessagingCard carMessagingCard3, Object obj2, ImportantInfo importantInfo, InclusionDetails inclusionDetails, List list2, List list3, TitleSubInfo titleSubInfo, CarMessagingCard carMessagingCard4, PriceDetails priceDetails, PriceSummary priceSummary, List list4, RentalLocations rentalLocations, TripsSaveItemWrapper tripsSaveItemWrapper, RentalProtectionInfo rentalProtectionInfo, ReviewsSummary reviewsSummary, CarMessagingCard carMessagingCard5, ShareFeedbackAction shareFeedbackAction, TitleSubInfo titleSubInfo2, Object obj3, VariantsSummary variantsSummary, Vehicle vehicle, Vendor vendor, OneKeyDetails oneKeyDetails, CarDetailQuery.DirectFeedbackListing zVar, CarActionableItem carActionableItem, CarDetailQuery.PaymentReassuranceMessage n1Var, int i14, int i15, Object obj4) {
        CarDetailQuery.PaymentReassuranceMessage n1Var2;
        CarActionableItem carActionableItem2;
        PriceSummary priceSummary2;
        List list5;
        RentalLocations rentalLocations2;
        TripsSaveItemWrapper tripsSaveItemWrapper2;
        RentalProtectionInfo rentalProtectionInfo2;
        ReviewsSummary reviewsSummary2;
        CarMessagingCard carMessagingCard6;
        ShareFeedbackAction shareFeedbackAction2;
        TitleSubInfo titleSubInfo3;
        Object obj5;
        VariantsSummary variantsSummary2;
        Vehicle vehicle2;
        Vendor vendor2;
        OneKeyDetails oneKeyDetails2;
        CarDetailQuery.DirectFeedbackListing zVar2;
        TitleSubInfo titleSubInfo4;
        AvailableAccessories availableAccessories2;
        String str2;
        Object obj6;
        CarMessagingCard carMessagingCard7;
        DetailSummary detailSummary2;
        CarMessagingCard carMessagingCard8;
        CarMessagingCard carMessagingCard9;
        Object obj7;
        ImportantInfo importantInfo2;
        InclusionDetails inclusionDetails2;
        List list6;
        List list7;
        CarMessagingCard carMessagingCard10;
        PriceDetails priceDetails2;
        AdditionalBenefits additionalBenefits2;
        List list8 = (i14 & 1) != 0 ? carDetails.actionableConfidenceMessages : list;
        AdditionalBenefits additionalBenefits3 = (i14 & 2) != 0 ? carDetails.additionalBenefits : additionalBenefits;
        AvailableAccessories availableAccessories3 = (i14 & 4) != 0 ? carDetails.availableAccessories : availableAccessories;
        String str3 = (i14 & 8) != 0 ? carDetails.carOfferToken : str;
        Object obj8 = (i14 & 16) != 0 ? carDetails.carSearchLink : obj;
        CarMessagingCard carMessagingCard11 = (i14 & 32) != 0 ? carDetails.deal : carMessagingCard;
        DetailSummary detailSummary3 = (i14 & 64) != 0 ? carDetails.detailSummary : detailSummary;
        CarMessagingCard carMessagingCard12 = (i14 & 128) != 0 ? carDetails.dropOffCharge : carMessagingCard2;
        CarMessagingCard carMessagingCard13 = (i14 & 256) != 0 ? carDetails.easeCancel : carMessagingCard3;
        Object obj9 = (i14 & 512) != 0 ? carDetails.enhancedCleanlinessInfo : obj2;
        ImportantInfo importantInfo3 = (i14 & 1024) != 0 ? carDetails.importantInfo : importantInfo;
        InclusionDetails inclusionDetails3 = (i14 & 2048) != 0 ? carDetails.inclusionsDetail : inclusionDetails;
        List list9 = (i14 & 4096) != 0 ? carDetails.loyaltyInfo : list2;
        List list10 = (i14 & Segment.SIZE) != 0 ? carDetails.offerBadges : list3;
        List list11 = list8;
        TitleSubInfo titleSubInfo5 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? carDetails.onlineCheckInInfo : titleSubInfo;
        CarMessagingCard carMessagingCard14 = (i14 & 32768) != 0 ? carDetails.priceAlert : carMessagingCard4;
        PriceDetails priceDetails3 = (i14 & 65536) != 0 ? carDetails.priceDetails : priceDetails;
        PriceSummary priceSummary3 = (i14 & 131072) != 0 ? carDetails.priceSummary : priceSummary;
        List list12 = (i14 & 262144) != 0 ? carDetails.promotions : list4;
        RentalLocations rentalLocations3 = (i14 & 524288) != 0 ? carDetails.rentalLocations : rentalLocations;
        TripsSaveItemWrapper tripsSaveItemWrapper3 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? carDetails.tripsSaveItemWrapper : tripsSaveItemWrapper;
        RentalProtectionInfo rentalProtectionInfo3 = (i14 & 2097152) != 0 ? carDetails.rentalProtectionInfo : rentalProtectionInfo;
        ReviewsSummary reviewsSummary3 = (i14 & 4194304) != 0 ? carDetails.reviewsSummary : reviewsSummary;
        CarMessagingCard carMessagingCard15 = (i14 & 8388608) != 0 ? carDetails.saleUnlocked : carMessagingCard5;
        ShareFeedbackAction shareFeedbackAction3 = (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? carDetails.shareFeedbackAction : shareFeedbackAction;
        TitleSubInfo titleSubInfo6 = (i14 & 33554432) != 0 ? carDetails.skipTheCounterInfo : titleSubInfo2;
        Object obj10 = (i14 & 67108864) != 0 ? carDetails.telesales : obj3;
        VariantsSummary variantsSummary3 = (i14 & 134217728) != 0 ? carDetails.variantsSummary : variantsSummary;
        Vehicle vehicle3 = (i14 & 268435456) != 0 ? carDetails.vehicle : vehicle;
        Vendor vendor3 = (i14 & 536870912) != 0 ? carDetails.vendor : vendor;
        OneKeyDetails oneKeyDetails3 = (i14 & 1073741824) != 0 ? carDetails.oneKeyDetails : oneKeyDetails;
        CarDetailQuery.DirectFeedbackListing zVar3 = (i14 & Integer.MIN_VALUE) != 0 ? carDetails.directFeedbackListing : zVar;
        CarActionableItem carActionableItem3 = (i15 & 1) != 0 ? carDetails.reserveAction : carActionableItem;
        if ((i15 & 2) != 0) {
            carActionableItem2 = carActionableItem3;
            n1Var2 = carDetails.paymentReassuranceMessage;
            list5 = list12;
            rentalLocations2 = rentalLocations3;
            tripsSaveItemWrapper2 = tripsSaveItemWrapper3;
            rentalProtectionInfo2 = rentalProtectionInfo3;
            reviewsSummary2 = reviewsSummary3;
            carMessagingCard6 = carMessagingCard15;
            shareFeedbackAction2 = shareFeedbackAction3;
            titleSubInfo3 = titleSubInfo6;
            obj5 = obj10;
            variantsSummary2 = variantsSummary3;
            vehicle2 = vehicle3;
            vendor2 = vendor3;
            oneKeyDetails2 = oneKeyDetails3;
            zVar2 = zVar3;
            titleSubInfo4 = titleSubInfo5;
            str2 = str3;
            obj6 = obj8;
            carMessagingCard7 = carMessagingCard11;
            detailSummary2 = detailSummary3;
            carMessagingCard8 = carMessagingCard12;
            carMessagingCard9 = carMessagingCard13;
            obj7 = obj9;
            importantInfo2 = importantInfo3;
            inclusionDetails2 = inclusionDetails3;
            list6 = list9;
            list7 = list10;
            carMessagingCard10 = carMessagingCard14;
            priceDetails2 = priceDetails3;
            priceSummary2 = priceSummary3;
            additionalBenefits2 = additionalBenefits3;
            availableAccessories2 = availableAccessories3;
        } else {
            n1Var2 = n1Var;
            carActionableItem2 = carActionableItem3;
            priceSummary2 = priceSummary3;
            list5 = list12;
            rentalLocations2 = rentalLocations3;
            tripsSaveItemWrapper2 = tripsSaveItemWrapper3;
            rentalProtectionInfo2 = rentalProtectionInfo3;
            reviewsSummary2 = reviewsSummary3;
            carMessagingCard6 = carMessagingCard15;
            shareFeedbackAction2 = shareFeedbackAction3;
            titleSubInfo3 = titleSubInfo6;
            obj5 = obj10;
            variantsSummary2 = variantsSummary3;
            vehicle2 = vehicle3;
            vendor2 = vendor3;
            oneKeyDetails2 = oneKeyDetails3;
            zVar2 = zVar3;
            titleSubInfo4 = titleSubInfo5;
            availableAccessories2 = availableAccessories3;
            str2 = str3;
            obj6 = obj8;
            carMessagingCard7 = carMessagingCard11;
            detailSummary2 = detailSummary3;
            carMessagingCard8 = carMessagingCard12;
            carMessagingCard9 = carMessagingCard13;
            obj7 = obj9;
            importantInfo2 = importantInfo3;
            inclusionDetails2 = inclusionDetails3;
            list6 = list9;
            list7 = list10;
            carMessagingCard10 = carMessagingCard14;
            priceDetails2 = priceDetails3;
            additionalBenefits2 = additionalBenefits3;
        }
        return carDetails.copy(list11, additionalBenefits2, availableAccessories2, str2, obj6, carMessagingCard7, detailSummary2, carMessagingCard8, carMessagingCard9, obj7, importantInfo2, inclusionDetails2, list6, list7, titleSubInfo4, carMessagingCard10, priceDetails2, priceSummary2, list5, rentalLocations2, tripsSaveItemWrapper2, rentalProtectionInfo2, reviewsSummary2, carMessagingCard6, shareFeedbackAction2, titleSubInfo3, obj5, variantsSummary2, vehicle2, vendor2, oneKeyDetails2, zVar2, carActionableItem2, n1Var2);
    }

    @NotNull
    public final List<ActionableConfidenceMessage> component1() {
        return this.actionableConfidenceMessages;
    }

    /* renamed from: component10, reason: from getter */
    public final Object getEnhancedCleanlinessInfo() {
        return this.enhancedCleanlinessInfo;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final ImportantInfo getImportantInfo() {
        return this.importantInfo;
    }

    /* renamed from: component12, reason: from getter */
    public final InclusionDetails getInclusionsDetail() {
        return this.inclusionsDetail;
    }

    public final List<CarPhrase> component13() {
        return this.loyaltyInfo;
    }

    public final List<OfferBadge> component14() {
        return this.offerBadges;
    }

    /* renamed from: component15, reason: from getter */
    public final TitleSubInfo getOnlineCheckInInfo() {
        return this.onlineCheckInInfo;
    }

    /* renamed from: component16, reason: from getter */
    public final CarMessagingCard getPriceAlert() {
        return this.priceAlert;
    }

    /* renamed from: component17, reason: from getter */
    public final PriceDetails getPriceDetails() {
        return this.priceDetails;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    @NotNull
    public final List<Object> component19() {
        return this.promotions;
    }

    /* renamed from: component2, reason: from getter */
    public final AdditionalBenefits getAdditionalBenefits() {
        return this.additionalBenefits;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final RentalLocations getRentalLocations() {
        return this.rentalLocations;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final TripsSaveItemWrapper getTripsSaveItemWrapper() {
        return this.tripsSaveItemWrapper;
    }

    /* renamed from: component22, reason: from getter */
    public final RentalProtectionInfo getRentalProtectionInfo() {
        return this.rentalProtectionInfo;
    }

    /* renamed from: component23, reason: from getter */
    public final ReviewsSummary getReviewsSummary() {
        return this.reviewsSummary;
    }

    /* renamed from: component24, reason: from getter */
    public final CarMessagingCard getSaleUnlocked() {
        return this.saleUnlocked;
    }

    /* renamed from: component25, reason: from getter */
    public final ShareFeedbackAction getShareFeedbackAction() {
        return this.shareFeedbackAction;
    }

    /* renamed from: component26, reason: from getter */
    public final TitleSubInfo getSkipTheCounterInfo() {
        return this.skipTheCounterInfo;
    }

    /* renamed from: component27, reason: from getter */
    public final Object getTelesales() {
        return this.telesales;
    }

    @NotNull
    /* renamed from: component28, reason: from getter */
    public final VariantsSummary getVariantsSummary() {
        return this.variantsSummary;
    }

    @NotNull
    /* renamed from: component29, reason: from getter */
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    /* renamed from: component3, reason: from getter */
    public final AvailableAccessories getAvailableAccessories() {
        return this.availableAccessories;
    }

    /* renamed from: component30, reason: from getter */
    public final Vendor getVendor() {
        return this.vendor;
    }

    /* renamed from: component31, reason: from getter */
    public final OneKeyDetails getOneKeyDetails() {
        return this.oneKeyDetails;
    }

    /* renamed from: component32, reason: from getter */
    public final CarDetailQuery.DirectFeedbackListing getDirectFeedbackListing() {
        return this.directFeedbackListing;
    }

    /* renamed from: component33, reason: from getter */
    public final CarActionableItem getReserveAction() {
        return this.reserveAction;
    }

    /* renamed from: component34, reason: from getter */
    public final CarDetailQuery.PaymentReassuranceMessage getPaymentReassuranceMessage() {
        return this.paymentReassuranceMessage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCarOfferToken() {
        return this.carOfferToken;
    }

    /* renamed from: component5, reason: from getter */
    public final Object getCarSearchLink() {
        return this.carSearchLink;
    }

    /* renamed from: component6, reason: from getter */
    public final CarMessagingCard getDeal() {
        return this.deal;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final DetailSummary getDetailSummary() {
        return this.detailSummary;
    }

    /* renamed from: component8, reason: from getter */
    public final CarMessagingCard getDropOffCharge() {
        return this.dropOffCharge;
    }

    /* renamed from: component9, reason: from getter */
    public final CarMessagingCard getEaseCancel() {
        return this.easeCancel;
    }

    @NotNull
    public final CarDetails copy(@NotNull List<ActionableConfidenceMessage> actionableConfidenceMessages, AdditionalBenefits additionalBenefits, AvailableAccessories availableAccessories, String carOfferToken, Object carSearchLink, CarMessagingCard deal, @NotNull DetailSummary detailSummary, CarMessagingCard dropOffCharge, CarMessagingCard easeCancel, Object enhancedCleanlinessInfo, @NotNull ImportantInfo importantInfo, InclusionDetails inclusionsDetail, List<CarPhrase> loyaltyInfo, List<OfferBadge> offerBadges, TitleSubInfo onlineCheckInInfo, CarMessagingCard priceAlert, PriceDetails priceDetails, @NotNull PriceSummary priceSummary, @NotNull List<? extends Object> promotions, @NotNull RentalLocations rentalLocations, @NotNull TripsSaveItemWrapper tripsSaveItemWrapper, RentalProtectionInfo rentalProtectionInfo, ReviewsSummary reviewsSummary, CarMessagingCard saleUnlocked, ShareFeedbackAction shareFeedbackAction, TitleSubInfo skipTheCounterInfo, Object telesales, @NotNull VariantsSummary variantsSummary, @NotNull Vehicle vehicle, Vendor vendor, OneKeyDetails oneKeyDetails, CarDetailQuery.DirectFeedbackListing directFeedbackListing, CarActionableItem reserveAction, CarDetailQuery.PaymentReassuranceMessage paymentReassuranceMessage) {
        Intrinsics.checkNotNullParameter(actionableConfidenceMessages, "actionableConfidenceMessages");
        Intrinsics.checkNotNullParameter(detailSummary, "detailSummary");
        Intrinsics.checkNotNullParameter(importantInfo, "importantInfo");
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        Intrinsics.checkNotNullParameter(rentalLocations, "rentalLocations");
        Intrinsics.checkNotNullParameter(tripsSaveItemWrapper, "tripsSaveItemWrapper");
        Intrinsics.checkNotNullParameter(variantsSummary, "variantsSummary");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        return new CarDetails(actionableConfidenceMessages, additionalBenefits, availableAccessories, carOfferToken, carSearchLink, deal, detailSummary, dropOffCharge, easeCancel, enhancedCleanlinessInfo, importantInfo, inclusionsDetail, loyaltyInfo, offerBadges, onlineCheckInInfo, priceAlert, priceDetails, priceSummary, promotions, rentalLocations, tripsSaveItemWrapper, rentalProtectionInfo, reviewsSummary, saleUnlocked, shareFeedbackAction, skipTheCounterInfo, telesales, variantsSummary, vehicle, vendor, oneKeyDetails, directFeedbackListing, reserveAction, paymentReassuranceMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDetails)) {
            return false;
        }
        CarDetails carDetails = (CarDetails) other;
        return Intrinsics.m123810e(this.actionableConfidenceMessages, carDetails.actionableConfidenceMessages) && Intrinsics.m123810e(this.additionalBenefits, carDetails.additionalBenefits) && Intrinsics.m123810e(this.availableAccessories, carDetails.availableAccessories) && Intrinsics.m123810e(this.carOfferToken, carDetails.carOfferToken) && Intrinsics.m123810e(this.carSearchLink, carDetails.carSearchLink) && Intrinsics.m123810e(this.deal, carDetails.deal) && Intrinsics.m123810e(this.detailSummary, carDetails.detailSummary) && Intrinsics.m123810e(this.dropOffCharge, carDetails.dropOffCharge) && Intrinsics.m123810e(this.easeCancel, carDetails.easeCancel) && Intrinsics.m123810e(this.enhancedCleanlinessInfo, carDetails.enhancedCleanlinessInfo) && Intrinsics.m123810e(this.importantInfo, carDetails.importantInfo) && Intrinsics.m123810e(this.inclusionsDetail, carDetails.inclusionsDetail) && Intrinsics.m123810e(this.loyaltyInfo, carDetails.loyaltyInfo) && Intrinsics.m123810e(this.offerBadges, carDetails.offerBadges) && Intrinsics.m123810e(this.onlineCheckInInfo, carDetails.onlineCheckInInfo) && Intrinsics.m123810e(this.priceAlert, carDetails.priceAlert) && Intrinsics.m123810e(this.priceDetails, carDetails.priceDetails) && Intrinsics.m123810e(this.priceSummary, carDetails.priceSummary) && Intrinsics.m123810e(this.promotions, carDetails.promotions) && Intrinsics.m123810e(this.rentalLocations, carDetails.rentalLocations) && Intrinsics.m123810e(this.tripsSaveItemWrapper, carDetails.tripsSaveItemWrapper) && Intrinsics.m123810e(this.rentalProtectionInfo, carDetails.rentalProtectionInfo) && Intrinsics.m123810e(this.reviewsSummary, carDetails.reviewsSummary) && Intrinsics.m123810e(this.saleUnlocked, carDetails.saleUnlocked) && Intrinsics.m123810e(this.shareFeedbackAction, carDetails.shareFeedbackAction) && Intrinsics.m123810e(this.skipTheCounterInfo, carDetails.skipTheCounterInfo) && Intrinsics.m123810e(this.telesales, carDetails.telesales) && Intrinsics.m123810e(this.variantsSummary, carDetails.variantsSummary) && Intrinsics.m123810e(this.vehicle, carDetails.vehicle) && Intrinsics.m123810e(this.vendor, carDetails.vendor) && Intrinsics.m123810e(this.oneKeyDetails, carDetails.oneKeyDetails) && Intrinsics.m123810e(this.directFeedbackListing, carDetails.directFeedbackListing) && Intrinsics.m123810e(this.reserveAction, carDetails.reserveAction) && Intrinsics.m123810e(this.paymentReassuranceMessage, carDetails.paymentReassuranceMessage);
    }

    @NotNull
    public final List<ActionableConfidenceMessage> getActionableConfidenceMessages() {
        return this.actionableConfidenceMessages;
    }

    public final AdditionalBenefits getAdditionalBenefits() {
        return this.additionalBenefits;
    }

    public final AvailableAccessories getAvailableAccessories() {
        return this.availableAccessories;
    }

    public final String getCarOfferToken() {
        return this.carOfferToken;
    }

    public final Object getCarSearchLink() {
        return this.carSearchLink;
    }

    public final CarMessagingCard getDeal() {
        return this.deal;
    }

    @NotNull
    public final DetailSummary getDetailSummary() {
        return this.detailSummary;
    }

    public final CarDetailQuery.DirectFeedbackListing getDirectFeedbackListing() {
        return this.directFeedbackListing;
    }

    public final CarMessagingCard getDropOffCharge() {
        return this.dropOffCharge;
    }

    public final CarMessagingCard getEaseCancel() {
        return this.easeCancel;
    }

    public final Object getEnhancedCleanlinessInfo() {
        return this.enhancedCleanlinessInfo;
    }

    @NotNull
    public final ImportantInfo getImportantInfo() {
        return this.importantInfo;
    }

    public final InclusionDetails getInclusionsDetail() {
        return this.inclusionsDetail;
    }

    public final List<CarPhrase> getLoyaltyInfo() {
        return this.loyaltyInfo;
    }

    public final List<OfferBadge> getOfferBadges() {
        return this.offerBadges;
    }

    public final OneKeyDetails getOneKeyDetails() {
        return this.oneKeyDetails;
    }

    public final TitleSubInfo getOnlineCheckInInfo() {
        return this.onlineCheckInInfo;
    }

    public final CarDetailQuery.PaymentReassuranceMessage getPaymentReassuranceMessage() {
        return this.paymentReassuranceMessage;
    }

    public final CarMessagingCard getPriceAlert() {
        return this.priceAlert;
    }

    public final PriceDetails getPriceDetails() {
        return this.priceDetails;
    }

    @NotNull
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    @NotNull
    public final List<Object> getPromotions() {
        return this.promotions;
    }

    @NotNull
    public final RentalLocations getRentalLocations() {
        return this.rentalLocations;
    }

    public final RentalProtectionInfo getRentalProtectionInfo() {
        return this.rentalProtectionInfo;
    }

    public final CarActionableItem getReserveAction() {
        return this.reserveAction;
    }

    public final ReviewsSummary getReviewsSummary() {
        return this.reviewsSummary;
    }

    public final CarMessagingCard getSaleUnlocked() {
        return this.saleUnlocked;
    }

    public final ShareFeedbackAction getShareFeedbackAction() {
        return this.shareFeedbackAction;
    }

    public final TitleSubInfo getSkipTheCounterInfo() {
        return this.skipTheCounterInfo;
    }

    public final Object getTelesales() {
        return this.telesales;
    }

    @NotNull
    public final TripsSaveItemWrapper getTripsSaveItemWrapper() {
        return this.tripsSaveItemWrapper;
    }

    @NotNull
    public final VariantsSummary getVariantsSummary() {
        return this.variantsSummary;
    }

    @NotNull
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final Vendor getVendor() {
        return this.vendor;
    }

    public int hashCode() {
        int iHashCode = this.actionableConfidenceMessages.hashCode() * 31;
        AdditionalBenefits additionalBenefits = this.additionalBenefits;
        int iHashCode2 = (iHashCode + (additionalBenefits == null ? 0 : additionalBenefits.hashCode())) * 31;
        AvailableAccessories availableAccessories = this.availableAccessories;
        int iHashCode3 = (iHashCode2 + (availableAccessories == null ? 0 : availableAccessories.hashCode())) * 31;
        String str = this.carOfferToken;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.carSearchLink;
        int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        CarMessagingCard carMessagingCard = this.deal;
        int iHashCode6 = (((iHashCode5 + (carMessagingCard == null ? 0 : carMessagingCard.hashCode())) * 31) + this.detailSummary.hashCode()) * 31;
        CarMessagingCard carMessagingCard2 = this.dropOffCharge;
        int iHashCode7 = (iHashCode6 + (carMessagingCard2 == null ? 0 : carMessagingCard2.hashCode())) * 31;
        CarMessagingCard carMessagingCard3 = this.easeCancel;
        int iHashCode8 = (iHashCode7 + (carMessagingCard3 == null ? 0 : carMessagingCard3.hashCode())) * 31;
        Object obj2 = this.enhancedCleanlinessInfo;
        int iHashCode9 = (((iHashCode8 + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.importantInfo.hashCode()) * 31;
        InclusionDetails inclusionDetails = this.inclusionsDetail;
        int iHashCode10 = (iHashCode9 + (inclusionDetails == null ? 0 : inclusionDetails.hashCode())) * 31;
        List<CarPhrase> list = this.loyaltyInfo;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List<OfferBadge> list2 = this.offerBadges;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        TitleSubInfo titleSubInfo = this.onlineCheckInInfo;
        int iHashCode13 = (iHashCode12 + (titleSubInfo == null ? 0 : titleSubInfo.hashCode())) * 31;
        CarMessagingCard carMessagingCard4 = this.priceAlert;
        int iHashCode14 = (iHashCode13 + (carMessagingCard4 == null ? 0 : carMessagingCard4.hashCode())) * 31;
        PriceDetails priceDetails = this.priceDetails;
        int iHashCode15 = (((((((((iHashCode14 + (priceDetails == null ? 0 : priceDetails.hashCode())) * 31) + this.priceSummary.hashCode()) * 31) + this.promotions.hashCode()) * 31) + this.rentalLocations.hashCode()) * 31) + this.tripsSaveItemWrapper.hashCode()) * 31;
        RentalProtectionInfo rentalProtectionInfo = this.rentalProtectionInfo;
        int iHashCode16 = (iHashCode15 + (rentalProtectionInfo == null ? 0 : rentalProtectionInfo.hashCode())) * 31;
        ReviewsSummary reviewsSummary = this.reviewsSummary;
        int iHashCode17 = (iHashCode16 + (reviewsSummary == null ? 0 : reviewsSummary.hashCode())) * 31;
        CarMessagingCard carMessagingCard5 = this.saleUnlocked;
        int iHashCode18 = (iHashCode17 + (carMessagingCard5 == null ? 0 : carMessagingCard5.hashCode())) * 31;
        ShareFeedbackAction shareFeedbackAction = this.shareFeedbackAction;
        int iHashCode19 = (iHashCode18 + (shareFeedbackAction == null ? 0 : shareFeedbackAction.hashCode())) * 31;
        TitleSubInfo titleSubInfo2 = this.skipTheCounterInfo;
        int iHashCode20 = (iHashCode19 + (titleSubInfo2 == null ? 0 : titleSubInfo2.hashCode())) * 31;
        Object obj3 = this.telesales;
        int iHashCode21 = (((((iHashCode20 + (obj3 == null ? 0 : obj3.hashCode())) * 31) + this.variantsSummary.hashCode()) * 31) + this.vehicle.hashCode()) * 31;
        Vendor vendor = this.vendor;
        int iHashCode22 = (iHashCode21 + (vendor == null ? 0 : vendor.hashCode())) * 31;
        OneKeyDetails oneKeyDetails = this.oneKeyDetails;
        int iHashCode23 = (iHashCode22 + (oneKeyDetails == null ? 0 : oneKeyDetails.hashCode())) * 31;
        CarDetailQuery.DirectFeedbackListing zVar = this.directFeedbackListing;
        int iHashCode24 = (iHashCode23 + (zVar == null ? 0 : zVar.hashCode())) * 31;
        CarActionableItem carActionableItem = this.reserveAction;
        int iHashCode25 = (iHashCode24 + (carActionableItem == null ? 0 : carActionableItem.hashCode())) * 31;
        CarDetailQuery.PaymentReassuranceMessage n1Var = this.paymentReassuranceMessage;
        return iHashCode25 + (n1Var != null ? n1Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarDetails(actionableConfidenceMessages=" + this.actionableConfidenceMessages + ", additionalBenefits=" + this.additionalBenefits + ", availableAccessories=" + this.availableAccessories + ", carOfferToken=" + this.carOfferToken + ", carSearchLink=" + this.carSearchLink + ", deal=" + this.deal + ", detailSummary=" + this.detailSummary + ", dropOffCharge=" + this.dropOffCharge + ", easeCancel=" + this.easeCancel + ", enhancedCleanlinessInfo=" + this.enhancedCleanlinessInfo + ", importantInfo=" + this.importantInfo + ", inclusionsDetail=" + this.inclusionsDetail + ", loyaltyInfo=" + this.loyaltyInfo + ", offerBadges=" + this.offerBadges + ", onlineCheckInInfo=" + this.onlineCheckInInfo + ", priceAlert=" + this.priceAlert + ", priceDetails=" + this.priceDetails + ", priceSummary=" + this.priceSummary + ", promotions=" + this.promotions + ", rentalLocations=" + this.rentalLocations + ", tripsSaveItemWrapper=" + this.tripsSaveItemWrapper + ", rentalProtectionInfo=" + this.rentalProtectionInfo + ", reviewsSummary=" + this.reviewsSummary + ", saleUnlocked=" + this.saleUnlocked + ", shareFeedbackAction=" + this.shareFeedbackAction + ", skipTheCounterInfo=" + this.skipTheCounterInfo + ", telesales=" + this.telesales + ", variantsSummary=" + this.variantsSummary + ", vehicle=" + this.vehicle + ", vendor=" + this.vendor + ", oneKeyDetails=" + this.oneKeyDetails + ", directFeedbackListing=" + this.directFeedbackListing + ", reserveAction=" + this.reserveAction + ", paymentReassuranceMessage=" + this.paymentReassuranceMessage + ")";
    }
}
