package io.ably.lib.http;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.JsonSyntaxException;
import io.ably.lib.http.Http;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.Callback;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.HttpPaginatedResponse;
import io.ably.lib.types.Param;
import io.ably.lib.util.Serialisation;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes11.dex */
public class HttpPaginatedQuery implements HttpCore.ResponseHandler<HttpPaginatedResponse> {
    static final HttpCore.BodyHandler<AbstractC19433k> jsonArrayResponseHandler = new HttpCore.BodyHandler<AbstractC19433k>() { // from class: io.ably.lib.http.HttpPaginatedQuery.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ably.lib.http.HttpCore.BodyHandler
        public AbstractC19433k[] handleResponseBody(String str, byte[] bArr) throws JsonSyntaxException, AblyException {
            if (!HttpConstants.ContentTypes.JSON.equals(str)) {
                throw AblyException.fromErrorInfo(new ErrorInfo("Unexpected content type: " + str, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 50000));
            }
            AbstractC19433k abstractC19433kM53979a = Serialisation.gsonParser.m53979a(new String(bArr, Charset.forName("UTF-8")));
            if (!abstractC19433kM53979a.m53958p()) {
                return new AbstractC19433k[]{abstractC19433kM53979a};
            }
            C19430h c19430hM53955j = abstractC19433kM53979a.m53955j();
            int size = c19430hM53955j.size();
            AbstractC19433k[] abstractC19433kArr = new AbstractC19433k[size];
            for (int i14 = 0; i14 < size; i14++) {
                abstractC19433kArr[i14] = c19430hM53955j.m53953y(i14);
            }
            return abstractC19433kArr;
        }
    };
    private final HttpCore.BodyHandler<AbstractC19433k> bodyHandler = jsonArrayResponseHandler;
    private final Http http;
    private final String method;
    private final String path;
    private final HttpCore.RequestBody requestBody;
    private final Param[] requestHeaders;
    private final Param[] requestParams;

    public class HttpPaginatedResult extends HttpPaginatedResponse {
        private AbstractC19433k[] contents;
        private String relCurrent;
        private String relFirst;
        private String relNext;

        private HttpPaginatedResponse execRel(String str) throws AblyException {
            if (str == null) {
                return null;
            }
            Matcher matcher = BasePaginatedQuery.urlPattern.matcher(str);
            if (!matcher.matches()) {
                throw AblyException.fromErrorInfo(new ErrorInfo("Unexpected link URL format", TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 50000));
            }
            String[] strArrSplit = matcher.group(2).split("&");
            Param[] paramArr = new Param[strArrSplit.length];
            for (int i14 = 0; i14 < strArrSplit.length; i14++) {
                try {
                    String[] strArrSplit2 = strArrSplit[i14].split("=");
                    paramArr[i14] = new Param(strArrSplit2[0], URLDecoder.decode(strArrSplit2.length >= 2 ? strArrSplit2[1] : "", "UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
            }
            return HttpPaginatedQuery.this.exec(paramArr);
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public HttpPaginatedResponse current() throws AblyException {
            return execRel(this.relCurrent);
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public HttpPaginatedResponse first() throws AblyException {
            return execRel(this.relFirst);
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public boolean hasCurrent() {
            return this.relCurrent != null;
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public boolean hasFirst() {
            return this.relFirst != null;
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public boolean hasNext() {
            return this.relNext != null;
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public boolean isLast() {
            return this.relNext == null;
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public AbstractC19433k[] items() {
            return this.contents;
        }

        @Override // io.ably.lib.types.HttpPaginatedResponse
        public HttpPaginatedResponse next() throws AblyException {
            return execRel(this.relNext);
        }

        private HttpPaginatedResult(HttpCore.Response response, ErrorInfo errorInfo) throws AblyException {
            this.statusCode = response.statusCode;
            this.headers = HttpUtils.toParamArray(response.headers);
            if (errorInfo != null) {
                this.errorCode = errorInfo.code;
                this.errorMessage = errorInfo.message;
            } else {
                this.success = true;
                if (response.body != null) {
                    this.contents = (AbstractC19433k[]) HttpPaginatedQuery.this.bodyHandler.handleResponseBody(response.contentType, response.body);
                }
            }
            List<String> headerFields = response.getHeaderFields(HttpConstants.Headers.LINK);
            if (headerFields != null) {
                HashMap<String, String> links = BasePaginatedQuery.parseLinks(headerFields);
                this.relFirst = links.get("first");
                this.relCurrent = links.get("current");
                this.relNext = links.get("next");
            }
        }
    }

    public HttpPaginatedQuery(Http http, String str, String str2, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody) {
        this.http = http;
        this.method = str;
        this.path = str2;
        this.requestHeaders = paramArr;
        this.requestParams = paramArr2;
        this.requestBody = requestBody;
    }

    public HttpPaginatedResponse exec() throws AblyException {
        return exec(this.requestParams);
    }

    public HttpPaginatedResponse exec(final Param[] paramArr) throws AblyException {
        return (HttpPaginatedResponse) this.http.request(new Http.Execute<HttpPaginatedResponse>() { // from class: io.ably.lib.http.HttpPaginatedQuery.1
            @Override // io.ably.lib.http.Http.Execute
            public void execute(HttpScheduler httpScheduler, Callback<HttpPaginatedResponse> callback) throws AblyException {
                httpScheduler.exec(HttpPaginatedQuery.this.path, HttpPaginatedQuery.this.method, HttpPaginatedQuery.this.requestHeaders, paramArr, HttpPaginatedQuery.this.requestBody, this, true, callback);
            }
        }).sync();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.ably.lib.http.HttpCore.ResponseHandler
    public HttpPaginatedResponse handleResponse(HttpCore.Response response, ErrorInfo errorInfo) throws AblyException {
        return new HttpPaginatedResult(response, errorInfo);
    }
}
